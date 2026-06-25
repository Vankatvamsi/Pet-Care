package petcaresystem.module5_sorting;

import java.util.ArrayList;
import petcaresystem.model.Pet;

public class HeapSortDiseases {

    void heapify(int arr[], int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) largest = left;
        if (right < n && arr[right] > arr[largest]) largest = right;

        if (largest != i) {
            int temp = arr[i]; arr[i] = arr[largest]; arr[largest] = temp;
            heapify(arr, n, largest);
        }
    }

    void sort(int arr[]) {
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);
        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0]; arr[0] = arr[i]; arr[i] = temp;
            heapify(arr, i, 0);
        }
    }

    public void sortDiseases(ArrayList<Pet> pets) {

        if (pets == null || pets.isEmpty()) {
            System.out.println("Heap Sort (Disease name lengths): No pet data available.");
            return;
        }

        int[] arr = new int[pets.size()];
        for (int i = 0; i < pets.size(); i++)
            arr[i] = pets.get(i).getDisease().length();

        HeapSortDiseases hs = new HeapSortDiseases();
        hs.sort(arr);

        System.out.print("Heap Sort (Disease name lengths): ");
        for (int i : arr) System.out.print(i + " ");
        System.out.println();
    }
}