package petcaresystem.module5_sorting;

import java.util.Stack;

public class QuickSortTreatments {

    int partition(int arr[], int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }

        int temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }

    void quickSort(int arr[], int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    public void sortTreatments(Stack<String> treatments) {

        if (treatments == null || treatments.isEmpty()) {
            System.out.println("Quick Sort (Treatments): No treatment data available.");
            return;
        }

        // Use name lengths as sortable values
        int[] arr = new int[treatments.size()];
        String[] names = treatments.toArray(new String[0]);
        for (int i = 0; i < names.length; i++)
            arr[i] = names[i].length();

        QuickSortTreatments qs = new QuickSortTreatments();
        qs.quickSort(arr, 0, arr.length - 1);

        System.out.print("Quick Sort (Treatment name lengths): ");
        for (int i : arr) System.out.print(i + " ");
        System.out.println();
    }
}