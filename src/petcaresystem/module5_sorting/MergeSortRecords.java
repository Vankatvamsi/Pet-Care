package petcaresystem.module5_sorting;

import java.util.ArrayList;
import petcaresystem.model.Pet;

public class MergeSortRecords {

    void merge(int arr[], int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;

        int L[] = new int[n1];
        int R[] = new int[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[l + i];
        for (int j = 0; j < n2; j++) R[j] = arr[m + 1 + j];

        int i = 0, j = 0, k = l;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) { arr[k] = L[i]; i++; }
            else { arr[k] = R[j]; j++; }
            k++;
        }

        while (i < n1) { arr[k] = L[i]; i++; k++; }
        while (j < n2) { arr[k] = R[j]; j++; k++; }
    }

    void sort(int arr[], int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            sort(arr, l, m);
            sort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    public void sortPetRecords(ArrayList<Pet> pets) {

        if (pets == null || pets.isEmpty()) {
            System.out.println("Merge Sort (Pet Ages): No pet data available.");
            return;
        }

        int[] arr = new int[pets.size()];
        for (int i = 0; i < pets.size(); i++)
            arr[i] = pets.get(i).getAge();

        MergeSortRecords ms = new MergeSortRecords();
        ms.sort(arr, 0, arr.length - 1);

        System.out.print("Merge Sort (Pet Ages): ");
        for (int i : arr) System.out.print(i + " ");
        System.out.println();
    }
}