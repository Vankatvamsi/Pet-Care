package petcaresystem.module2_indexing;

import java.util.TreeSet;
import java.util.ArrayList;
import petcaresystem.model.Pet;

public class BTreeIndex {

    public void searchPetIndex(ArrayList<Pet> pets) {
        if (pets == null || pets.isEmpty()) {
            System.out.println("B-Tree Index: No pet index data available.");
            return;
        }

        TreeSet<Integer> petIds = new TreeSet<>();
        for (Pet p : pets) {
            petIds.add(p.getPetId());
        }

        System.out.println("Pet Record Index:");
        for (int id : petIds) {
            System.out.println("  Pet ID: " + id);
        }
    }
}