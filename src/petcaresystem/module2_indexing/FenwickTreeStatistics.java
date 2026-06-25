package petcaresystem.module2_indexing;

import java.util.LinkedList;

public class FenwickTreeStatistics {

    static int[] BIT;
    static int n;

    static void update(int index, int value) {
        while (index <= n) {
            BIT[index] += value;
            index += index & (-index);
        }
    }

    static int query(int index) {
        int sum = 0;
        while (index > 0) {
            sum += BIT[index];
            index -= index & (-index);
        }
        return sum;
    }

    public void showVaccinationStatistics(LinkedList<String> vaccineQueue) {

        if (vaccineQueue == null || vaccineQueue.isEmpty()) {
            System.out.println("Fenwick Tree (Vaccination Stats): No vaccination data available.");
            return;
        }

        n = vaccineQueue.size();
        BIT = new int[n + 1];

        // Use name lengths as values
        int i = 1;
        for (String v : vaccineQueue) {
            update(i, v.length());
            i++;
        }

        System.out.println(
            "Fenwick Tree - Total vaccination name-length sum (all entries): "
                + query(n));
    }
}