package petcaresystem.module5_sorting;

import java.util.LinkedList;

public class RadixSortPetID {

    static int getMax(int arr[]) {
        int max = arr[0];
        for (int i : arr)
            if (i > max) max = i;
        return max;
    }

    static void countSort(int arr[], int exp) {
        int output[] = new int[arr.length];
        int count[] = new int[10];

        for (int i = 0; i < arr.length; i++)
            count[(arr[i] / exp) % 10]++;

        for (int i = 1; i < 10; i++)
            count[i] += count[i - 1];

        for (int i = arr.length - 1; i >= 0; i--) {
            output[count[(arr[i] / exp) % 10] - 1] = arr[i];
            count[(arr[i] / exp) % 10]--;
        }

        for (int i = 0; i < arr.length; i++)
            arr[i] = output[i];
    }

    static void radixSort(int arr[]) {
        int max = getMax(arr);
        for (int exp = 1; max / exp > 0; exp *= 10)
            countSort(arr, exp);
    }

    public void sortVaccinationRecords(LinkedList<String> vaccineQueue) {

        if (vaccineQueue == null || vaccineQueue.isEmpty()) {
            System.out.println("Radix Sort (Vaccine Queue): No vaccination data available.");
            return;
        }

        // Use the hash codes of vaccine names as numeric representation
        int[] arr = new int[vaccineQueue.size()];
        String[] names = vaccineQueue.toArray(new String[0]);

        for (int i = 0; i < names.length; i++)
            arr[i] = Math.abs(names[i].hashCode()) % 10000;

        radixSort(arr);

        System.out.print("Radix Sort (Vaccine Records by hash): ");
        for (int i : arr)
            System.out.print(i + " ");
        System.out.println();
    }
}