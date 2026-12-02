public class QuickSort {

    public static void quickSort(int[] arr, int si, int ei) {
        // Base Case: 0 or 1 element is already sorted
        if (si >= ei) {
            return;
        }

        // 1. Partition the array and get the pivot's final sorted index
        int pIdx = partition(arr, si, ei);

        // 2. Recursively sort elements before and after the pivot
        quickSort(arr, si, pIdx - 1);   // Left part (Notice: pIdx itself is excluded!)
        quickSort(arr, pIdx + 1, ei);   // Right part
    }

    public static int partition(int[] arr, int si, int ei) {
        int pivot = arr[ei]; // Choose last element as pivot
        int i = si - 1;      // Tracks the boundary of elements <= pivot

        for (int j = si; j < ei; j++) {
            // If current element is smaller than or equal to pivot, swap it into the left zone
            if (arr[j] <= pivot) {
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }

        // Place the pivot right after the last smaller element (its permanent sorted spot)
        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;

        return i; // Return the pivot's final index
    }

    public static void main(String[] args) {
        int[] arr = {6, 3, 9, 8, 2, 5};

        quickSort(arr, 0, arr.length - 1);

        for (int num : arr) {
            System.out.print(num + " ");
        }
        // Output: 2 3 5 6 8 9
    }
}