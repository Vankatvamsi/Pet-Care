package petcaresystem.module5_sorting;

import java.util.ArrayList;
import petcaresystem.model.Pet;

public class CountingSortPetID {

    public void sortPetIDs(ArrayList<Pet> pets) {

        if (pets == null || pets.isEmpty()) {
            System.out.println("Counting Sort (Pet IDs): No pet data available.");
            return;
        }

        int[] ids = new int[pets.size()];
        int max = 0;

        for (int i = 0; i < pets.size(); i++) {
            ids[i] = pets.get(i).getPetId();
            if (ids[i] > max) max = ids[i];
        }

        int[] count = new int[max + 1];
        for (int num : ids) count[num]++;

        System.out.print("Counting Sort (Pet IDs): ");
        for (int i = 0; i <= max; i++) {
            while (count[i] > 0) {
                System.out.print(i + " ");
                count[i]--;
            }
        }
        System.out.println();
    }
}