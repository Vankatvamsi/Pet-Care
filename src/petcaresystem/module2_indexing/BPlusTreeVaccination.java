package petcaresystem.module2_indexing;

import java.util.TreeMap;
import java.util.LinkedList;

public class BPlusTreeVaccination {

    public void searchVaccinationRecords(LinkedList<String> vaccineQueue) {
        if (vaccineQueue == null || vaccineQueue.isEmpty()) {
            System.out.println("B+ Tree Vaccination Index: No vaccination records available.");
            return;
        }

        TreeMap<Integer, String> vaccinations = new TreeMap<>();
        int key = 101;
        for (String petName : vaccineQueue) {
            vaccinations.put(key++, petName);
        }

        System.out.println("Vaccination Index (Keys starting 101):");
        vaccinations.forEach((id, name) ->
                System.out.println("  " + id + " -> " + name));
    }
}