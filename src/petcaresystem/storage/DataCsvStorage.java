package petcaresystem.storage;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Stack;

import petcaresystem.model.Pet;

public class DataCsvStorage {

    private static final String PETS_FILE = "data/pets.csv";
    private static final String APPOINTMENTS_FILE = "data/appointments.csv";
    private static final String VACCINATIONS_FILE = "data/vaccinations.csv";
    private static final String TREATMENTS_FILE = "data/treatments.csv";

    public static void loadAll(
            ArrayList<Pet> pets,
            LinkedList<String> appointments,
            Queue<String> vaccineQueue,
            Stack<String> treatments) {

        loadPets(pets);
        loadAppointments(appointments);
        loadVaccinationQueue(vaccineQueue);
        loadTreatments(treatments);
    }

    public static void saveAll(
            ArrayList<Pet> pets,
            LinkedList<String> appointments,
            Queue<String> vaccineQueue,
            Stack<String> treatments) {

        savePets(pets);
        saveAppointments(appointments);
        saveVaccinationQueue(vaccineQueue);
        saveTreatments(treatments);
    }

    public static void loadPets(ArrayList<Pet> pets) {
        Path path = Paths.get(PETS_FILE);
        if (!Files.exists(path)) {
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line = reader.readLine();
            if (line == null) {
                return;
            }

            String row;
            while ((row = reader.readLine()) != null) {
                if (row.trim().isEmpty()) {
                    continue;
                }

                String[] fields = CsvUtil.parseCsvLine(row);
                if (fields.length >= 4) {
                    int id = Integer.parseInt(fields[0].trim());
                    String name = fields[1].trim();
                    int age = Integer.parseInt(fields[2].trim());
                    String disease = fields[3].trim();
                    pets.add(new Pet(id, name, age, disease));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Warning: Could not load pets from CSV: " + e.getMessage());
        }
    }

    public static void savePets(ArrayList<Pet> pets) {
        try {
            Path path = Paths.get(PETS_FILE);
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }

            try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
                writer.write("petId,petName,age,disease");
                writer.newLine();
                for (Pet p : pets) {
                    writer.write(p.getPetId() + ","
                            + CsvUtil.escapeCsv(p.getPetName()) + ","
                            + p.getAge() + ","
                            + CsvUtil.escapeCsv(p.getDisease()));
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("Warning: Could not save pets to CSV: " + e.getMessage());
        }
    }

    public static void loadAppointments(LinkedList<String> appointments) {
        try {
            for (String item : CsvUtil.readSingleColumn(APPOINTMENTS_FILE, "appointment")) {
                appointments.add(item);
            }
        } catch (IOException e) {
            System.err.println("Warning: Could not load appointments from CSV: " + e.getMessage());
        }
    }

    public static void saveAppointments(LinkedList<String> appointments) {
        try {
            CsvUtil.writeSingleColumn(APPOINTMENTS_FILE, "appointment", appointments);
        } catch (IOException e) {
            System.err.println("Warning: Could not save appointments to CSV: " + e.getMessage());
        }
    }

    public static void loadVaccinationQueue(Queue<String> vaccineQueue) {
        try {
            for (String item : CsvUtil.readSingleColumn(VACCINATIONS_FILE, "petName")) {
                vaccineQueue.add(item);
            }
        } catch (IOException e) {
            System.err.println("Warning: Could not load vaccinations from CSV: " + e.getMessage());
        }
    }

    public static void saveVaccinationQueue(Queue<String> vaccineQueue) {
        try {
            CsvUtil.writeSingleColumn(VACCINATIONS_FILE, "petName", new ArrayList<>(vaccineQueue));
        } catch (IOException e) {
            System.err.println("Warning: Could not save vaccinations to CSV: " + e.getMessage());
        }
    }

    public static void loadTreatments(Stack<String> treatments) {
        try {
            List<String> items = CsvUtil.readSingleColumn(TREATMENTS_FILE, "treatment");
            for (String item : items) {
                treatments.push(item);
            }
        } catch (IOException e) {
            System.err.println("Warning: Could not load treatments from CSV: " + e.getMessage());
        }
    }

    public static void saveTreatments(Stack<String> treatments) {
        try {
            List<String> items = new ArrayList<>();
            for (int i = 0; i < treatments.size(); i++) {
                items.add(treatments.get(i));
            }
            CsvUtil.writeSingleColumn(TREATMENTS_FILE, "treatment", items);
        } catch (IOException e) {
            System.err.println("Warning: Could not save treatments to CSV: " + e.getMessage());
        }
    }
}
