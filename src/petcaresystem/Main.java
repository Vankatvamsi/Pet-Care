package petcaresystem;

import java.util.*;
import petcaresystem.model.Pet;
import petcaresystem.module1_trees.*;
import petcaresystem.module2_indexing.*;
import petcaresystem.module3_graphs.*;
import petcaresystem.module4_shortestpath.*;
import petcaresystem.module5_sorting.*;
import petcaresystem.module6_dp_greedy.*;
import petcaresystem.reports.*;
import petcaresystem.storage.DataCsvStorage;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static ArrayList<Pet> pets = new ArrayList<>();

    static LinkedList<String> appointments = new LinkedList<>();

    static LinkedList<String> vaccineQueue = new LinkedList<>();

    static Stack<String> treatments = new Stack<>();

    public static void main(String[] args) {

        DataCsvStorage.loadAll(pets, appointments, vaccineQueue, treatments);
        int loaded = pets.size() + appointments.size() + vaccineQueue.size() + treatments.size();
        if (loaded > 0) {
            System.out.println("Loaded data from CSV: "
                    + pets.size() + " pet(s), "
                    + appointments.size() + " appointment(s), "
                    + vaccineQueue.size() + " vaccination(s), "
                    + treatments.size() + " treatment(s).");
        }

        int choice;

        do {

            System.out.println("\n========== PETCARE SYSTEM ==========");

            System.out.println("1. Add Pet");
            System.out.println("2. View Pets");
            System.out.println("3. Book Appointment");
            System.out.println("4. Manage Vaccination");
            System.out.println("5. Manage Treatment");
            System.out.println("6. Find Nearest Clinic");
            System.out.println("7. Search Pet Records");
            System.out.println("8. View Clinic Network");
            System.out.println("9. Analyze Pet Data");
            System.out.println("10. Generate Reports");
            System.out.println("11. Exit");

            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch(choice) {

            case 1:
                addPet();
                break;

            case 2:
                displayPets();
                break;

            case 3:
                manageAppointments();
                break;

            case 4:
                manageVaccinations();
                break;

            case 5:
                manageTreatments();
                break;

            case 6:

                DijkstraClinicRoute d =
                        new DijkstraClinicRoute();

                d.findNearestClinic();

                break;

            case 7:

                searchPetRecords();

                break;

            case 8:

                viewClinicNetwork();

                break;

            case 9:

                analyzePetData();

                break;

            case 10:

                generateReports();

                break;

            case 11:

                DataCsvStorage.saveAll(pets, appointments, vaccineQueue, treatments);
                System.out.println("\nAll data saved. Thank You!");

                break;

            default:

                System.out.println("Invalid Choice");

            }

        } while(choice != 11);

    }
    static void addPet() {

        System.out.print("Pet ID : ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Pet Name : ");
        String name = sc.nextLine();

        System.out.print("Age : ");
        int age = sc.nextInt();

        sc.nextLine();

        System.out.print("Disease : ");
        String disease = sc.nextLine();

        pets.add(new Pet(id, name, age, disease));
        DataCsvStorage.savePets(pets);

        System.out.println("\nPet Added Successfully.");
    }

    static void displayPets() {

        if (pets.isEmpty()) {

            System.out.println("\nNo Pets Available.");
            return;
        }

        System.out.println("\n===== PET DETAILS =====");

        for (Pet p : pets) {

            System.out.println(p);
        }
    }

    static void manageAppointments() {

        System.out.println("\n===== APPOINTMENTS =====");
        System.out.println("1. Book Appointment");
        System.out.println("2. View Appointments");
        System.out.println("3. Complete Appointment");
        System.out.print("Enter Choice : ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

        case 1:
            System.out.print("Appointment Name : ");
            String appointment = sc.nextLine();
            appointments.add(appointment);
            DataCsvStorage.saveAppointments(appointments);
            System.out.println("\nAppointment Booked Successfully.");
            break;

        case 2:
            if (appointments.isEmpty()) {
                System.out.println("\nNo Appointments Available.");
                return;
            }
            System.out.println("\n----- APPOINTMENT LIST -----");
            int i = 1;
            for (String a : appointments) {
                System.out.println(i + ". " + a);
                i++;
            }
            break;

        case 3:
            if (appointments.isEmpty()) {
                System.out.println("\nNo Appointments Available.");
                return;
            }
            System.out.println("\n----- APPOINTMENT LIST -----");
            for (int j = 0; j < appointments.size(); j++) {
                System.out.println((j + 1) + ". " + appointments.get(j));
            }
            System.out.print("Enter appointment number to complete : ");
            int index = sc.nextInt() - 1;
            sc.nextLine();
            if (index < 0 || index >= appointments.size()) {
                System.out.println("\nInvalid appointment number.");
                return;
            }
            String completed = appointments.remove(index);
            DataCsvStorage.saveAppointments(appointments);
            System.out.println("\nAppointment completed and removed: " + completed);
            break;

        default:
            System.out.println("Invalid Choice");
        }
    }

    static void manageVaccinations() {

        System.out.println("\n===== VACCINATIONS =====");
        System.out.println("1. Add to Vaccination Queue");
        System.out.println("2. View Vaccination Queue");
        System.out.println("3. Complete Vaccination");
        System.out.print("Enter Choice : ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

        case 1:
            System.out.print("Pet Name : ");
            String pet = sc.nextLine();
            vaccineQueue.add(pet);
            DataCsvStorage.saveVaccinationQueue(vaccineQueue);
            System.out.println("\nVaccination Added Successfully.");
            break;

        case 2:
            if (vaccineQueue.isEmpty()) {
                System.out.println("\nNo Vaccinations in Queue.");
                return;
            }
            System.out.println("\n----- VACCINATION QUEUE -----");
            int i = 1;
            for (String v : vaccineQueue) {
                System.out.println(i + ". " + v);
                i++;
            }
            break;

        case 3:
            if (vaccineQueue.isEmpty()) {
                System.out.println("\nNo Vaccinations in Queue.");
                return;
            }
            System.out.println("\n----- VACCINATION QUEUE -----");
            int j = 1;
            for (String v : vaccineQueue) {
                System.out.println(j + ". " + v);
                j++;
            }
            System.out.print("Enter queue number to complete : ");
            int index = sc.nextInt() - 1;
            sc.nextLine();
            if (index < 0 || index >= vaccineQueue.size()) {
                System.out.println("\nInvalid queue number.");
                return;
            }
            String completed = vaccineQueue.remove(index);
            DataCsvStorage.saveVaccinationQueue(vaccineQueue);
            System.out.println("\nVaccination completed and removed: " + completed);
            break;

        default:
            System.out.println("Invalid Choice");
        }
    }

    static void manageTreatments() {

        System.out.println("\n===== TREATMENTS =====");
        System.out.println("1. Add Treatment");
        System.out.println("2. View Treatments");
        System.out.println("3. Complete Treatment");
        System.out.print("Enter Choice : ");

        int choice = sc.nextInt();
        sc.nextLine();

        switch (choice) {

        case 1:
            System.out.print("Treatment Name : ");
            String treatment = sc.nextLine();
            treatments.push(treatment);
            DataCsvStorage.saveTreatments(treatments);
            System.out.println("\nTreatment Added Successfully.");
            break;

        case 2:
            if (treatments.isEmpty()) {
                System.out.println("\nNo Treatments Available.");
                return;
            }
            System.out.println("\n----- TREATMENT STACK -----");
            for (int i = 0; i < treatments.size(); i++) {
                System.out.println((i + 1) + ". " + treatments.get(i));
            }
            break;

        case 3:
            if (treatments.isEmpty()) {
                System.out.println("\nNo Treatments Available.");
                return;
            }
            System.out.println("\n----- TREATMENT STACK -----");
            for (int j = 0; j < treatments.size(); j++) {
                System.out.println((j + 1) + ". " + treatments.get(j));
            }
            System.out.print("Enter treatment number to complete : ");
            int index = sc.nextInt() - 1;
            sc.nextLine();
            if (index < 0 || index >= treatments.size()) {
                System.out.println("\nInvalid treatment number.");
                return;
            }
            String completed = treatments.remove(index);
            DataCsvStorage.saveTreatments(treatments);
            System.out.println("\nTreatment completed and removed: " + completed);
            break;

        default:
            System.out.println("Invalid Choice");
        }
    }
    static void searchPetRecords() {

        System.out.println("\n===== SEARCH PET RECORDS =====");

        if (pets.isEmpty()) {
            System.out.println("No pet records available to search. Please add pets first.");
            return;
        }

        BSTPetRecords bst = new BSTPetRecords();
        bst.searchPetRecords(pets);

        AVLMedicalRecords avl = new AVLMedicalRecords();
        avl.searchMedicalRecords(pets);

        TreeTraversal traversal = new TreeTraversal();
        traversal.displayPetRecords(pets);

        BTreeIndex btree = new BTreeIndex();
        btree.searchPetIndex(pets);

        BPlusTreeVaccination bplus = new BPlusTreeVaccination();
        bplus.searchVaccinationRecords(vaccineQueue);
    }

    static void viewClinicNetwork() {

        System.out.println("\n===== CLINIC NETWORK =====");

        if (pets.isEmpty()) {
            System.out.println("No pet records or active clinic visits available. Please add pets first to simulate clinic network analytics.");
            return;
        }

        GraphRepresentation graph = new GraphRepresentation();
        graph.displayClinicNetwork();

        BFSNearestClinic bfs = new BFSNearestClinic();
        bfs.findConnectedClinics();

        DFSTreatmentNetwork dfs = new DFSTreatmentNetwork();
        dfs.displayTreatmentNetwork();

        PrimClinicNetwork prim = new PrimClinicNetwork();
        prim.buildClinicNetwork();

        KruskalClinicNetwork kruskal = new KruskalClinicNetwork();
        kruskal.buildReferralNetwork();

        DijkstraClinicRoute dijkstra = new DijkstraClinicRoute();
        dijkstra.findNearestClinic();

        BellmanFordReferral bellman = new BellmanFordReferral();
        bellman.findReferralPath();

        FloydWarshallConnectivity floyd = new FloydWarshallConnectivity();
        floyd.displayClinicConnectivity();

        TopologicalTreatmentSchedule topo =
                new TopologicalTreatmentSchedule();
        topo.generateTreatmentSchedule();
    }

    static void analyzePetData() {

        System.out.println("\n===== PET DATA ANALYSIS =====");

        boolean hasData = !pets.isEmpty()
                || !appointments.isEmpty()
                || !vaccineQueue.isEmpty()
                || !treatments.isEmpty();

        if (!hasData) {
            System.out.println("No data available to analyze. Please add pets, appointments, vaccinations, or treatments first.");
            return;
        }

        CountingSortPetID counting = new CountingSortPetID();
        counting.sortPetIDs(pets);

        RadixSortPetID radix = new RadixSortPetID();
        radix.sortVaccinationRecords(vaccineQueue);

        MergeSortRecords merge = new MergeSortRecords();
        merge.sortPetRecords(pets);

        QuickSortTreatments quick = new QuickSortTreatments();
        quick.sortTreatments(treatments);

        HeapSortDiseases heap = new HeapSortDiseases();
        heap.sortDiseases(pets);

        FenwickTreeStatistics fenwick =
                new FenwickTreeStatistics();
        fenwick.showVaccinationStatistics(vaccineQueue);

        SegmentTreeAnalytics segment =
                new SegmentTreeAnalytics();
        segment.showClinicAnalytics(pets);

        KnapsackTreatmentPlan knapsack =
                new KnapsackTreatmentPlan();
        knapsack.optimizeTreatmentPlan(pets);

        FractionalKnapsackResources fractional =
                new FractionalKnapsackResources();
        fractional.optimizeResourceAllocation(pets);

        ActivitySelectionAppointments activity =
                new ActivitySelectionAppointments();
        activity.scheduleAppointments(appointments);

        LCSMedicalHistory lcs =
                new LCSMedicalHistory();
        lcs.compareMedicalHistory(pets);

        LISHealthImprovement lis =
                new LISHealthImprovement();
        lis.analyzeHealthImprovement(pets);
    }

    static void generateReports() {

        System.out.println("\n===== REPORTS =====");

        PetReport.generateReport(pets);

        VaccinationReport.showReport(vaccineQueue);

        AnalyticsReport.showAnalytics(
                pets.size(),
                appointments.size(),
                treatments.size());
    }
}