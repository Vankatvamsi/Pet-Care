package petcaresystem.module2_indexing;

import java.util.ArrayList;
import petcaresystem.model.Pet;

public class SegmentTreeAnalytics {

    static int[] tree;

    static void build(int[] arr, int node, int start, int end) {
        if (start == end) {
            tree[node] = arr[start];
        } else {
            int mid = (start + end) / 2;
            build(arr, 2 * node, start, mid);
            build(arr, 2 * node + 1, mid + 1, end);
            tree[node] = tree[2 * node] + tree[2 * node + 1];
        }
    }

    static int query(int node, int start, int end, int l, int r) {
        if (r < start || end < l) return 0;
        if (l <= start && end <= r) return tree[node];
        int mid = (start + end) / 2;
        return query(2 * node, start, mid, l, r)
             + query(2 * node + 1, mid + 1, end, l, r);
    }

    public void showClinicAnalytics(ArrayList<Pet> pets) {

        if (pets == null || pets.isEmpty()) {
            System.out.println("Segment Tree (Pet Age Analytics): No pet data available.");
            return;
        }

        int[] ages = new int[pets.size()];
        for (int i = 0; i < pets.size(); i++)
            ages[i] = pets.get(i).getAge();

        tree = new int[4 * ages.length];
        build(ages, 1, 0, ages.length - 1);

        // Query total age of all pets
        int total = query(1, 0, ages.length - 1, 0, ages.length - 1);
        System.out.println("Segment Tree - Total age of all pets: " + total);

        // If more than 1 pet, show range query for first half
        if (ages.length > 1) {
            int mid = ages.length / 2;
            int half = query(1, 0, ages.length - 1, 0, mid - 1);
            System.out.println("Segment Tree - Total age (first half of pets): " + half);
        }
    }
}