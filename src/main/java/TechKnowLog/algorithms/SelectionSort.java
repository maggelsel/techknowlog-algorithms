package TechKnowLog.algorithms;

public class SelectionSort {
    public static int[] SelectionSort(int[] arr) {
        // Sorts a given array by selection sort
        // Input: An array consisting of [0..n-1] integers in unknown order
        // Output: An array consisting of [o..n-1] integers in ascending order

        for (int i = 0; i < arr.length - 1; i++) {
            // Find the minimum element in unsorted array
            int min = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }

            // Swap the found minimum element with the first element
            int temp = arr[min];
            arr[min] = arr[i];
            arr[i] = temp;
        }
        return arr;
    }
}

