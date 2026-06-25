package petcaresystem.module6_dp_greedy;

import java.util.ArrayList;
import java.util.Arrays;
import petcaresystem.model.Pet;

public class FractionalKnapsackResources {

    public void optimizeResourceAllocation(ArrayList<Pet> pets) {

        if (pets == null || pets.isEmpty()) {
            System.out.println("Fractional Knapsack (Resources): No pet data available to optimize.");
            return;
        }

        // value = petId, weight = age
        final int n = pets.size();
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;

        // Sort by value/weight ratio descending
        Arrays.sort(idx, (a, b) -> Double.compare(
            (double) pets.get(b).getPetId() / Math.max(1, pets.get(b).getAge()),
            (double) pets.get(a).getPetId() / Math.max(1, pets.get(a).getAge())));

        int totalAge = 0;
        for (Pet p : pets) totalAge += p.getAge();
        int capacity = Math.max(1, totalAge / 2);

        double result = 0.0;
        int rem = capacity;

        for (int i : idx) {
            int w = Math.max(1, pets.get(i).getAge());
            int v = pets.get(i).getPetId();
            if (rem >= w) {
                result += v;
                rem -= w;
            } else {
                result += ((double) v / w) * rem;
                break;
            }
        }

        System.out.printf("Fractional Knapsack - Max Resource Value (capacity=%d): %.2f%n", capacity, result);
    }
}