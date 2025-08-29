package TechKnowLog.examples;
import java.util.Arrays;
import static TechKnowLog.algorithms.SelectionSort.SelectionSort;

public class AlgorithmExamples {
    public static void main(String[] args) {
        int[] array = {64, 25, 12, 22, 11};
        System.out.println("Original: " + Arrays.toString(array));
        // Output: Original: [64, 25, 12, 22, 11]

        int[] sorted = SelectionSort(array);
        System.out.println("Sorted: " + Arrays.toString(sorted));
        //Sorted: [11, 12, 22, 25, 64]
    }
}
