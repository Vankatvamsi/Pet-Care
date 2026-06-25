package petcaresystem.module6_dp_greedy;

import java.util.ArrayList;
import petcaresystem.model.Pet;

public class LISHealthImprovement {

    public void analyzeHealthImprovement(ArrayList<Pet> pets) {

        if (pets == null || pets.isEmpty()) {
            System.out.println("LIS (Health Improvement): No pet data available to analyze.");
            return;
        }

        // Use pet ages as the sequence for LIS
        int n = pets.size();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++)
            arr[i] = pets.get(i).getAge();

        int[] lis = new int[n];
        for (int i = 0; i < n; i++) lis[i] = 1;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[i] > arr[j] && lis[i] < lis[j] + 1) {
                    lis[i] = lis[j] + 1;
                }
            }
        }

        int max = 0;
        for (int i = 0; i < n; i++) {
            if (lis[i] > max) max = lis[i];
        }

        System.out.println("LIS - Health Improvement Trend (by age sequence): " + max);
    }
}