package petcaresystem.module6_dp_greedy;

import java.util.ArrayList;
import petcaresystem.model.Pet;

public class KnapsackTreatmentPlan {

    static int knapsack(int W, int wt[], int val[], int n) {
        int dp[][] = new int[n + 1][W + 1];
        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                if (i == 0 || w == 0)
                    dp[i][w] = 0;
                else if (wt[i - 1] <= w)
                    dp[i][w] = Math.max(val[i - 1] + dp[i - 1][w - wt[i - 1]], dp[i - 1][w]);
                else
                    dp[i][w] = dp[i - 1][w];
            }
        }
        return dp[n][W];
    }

    public void optimizeTreatmentPlan(ArrayList<Pet> pets) {

        if (pets == null || pets.isEmpty()) {
            System.out.println("Knapsack (Treatment Plan): No pet data available to optimize.");
            return;
        }

        // Use pet age as weight and pet ID as value
        int n = pets.size();
        int[] weight = new int[n];
        int[] value  = new int[n];

        for (int i = 0; i < n; i++) {
            weight[i] = pets.get(i).getAge();
            value[i]  = pets.get(i).getPetId();
        }

        // Capacity = sum of all ages / 2 (fair budget)
        int capacity = 0;
        for (int w : weight) capacity += w;
        capacity = Math.max(1, capacity / 2);

        System.out.println(
            "Knapsack - Best Treatment Value (capacity=" + capacity + "): "
                + knapsack(capacity, weight, value, n));
    }
}