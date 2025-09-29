package algorithms;

import metrics.PerformanceTracker;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

/**
 * CLI interface for running Selection Sort with different input sizes.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        // generate random array
        int[] arr = new Random().ints(n, 0, 100).toArray();

        System.out.println("Original array (first 20 elements): " +
                Arrays.toString(Arrays.copyOf(arr, Math.min(arr.length, 20))));

        PerformanceTracker tracker = new PerformanceTracker();
        SelectionSort.sort(arr, tracker);

        System.out.println("Sorted array (first 20 elements): " +
                Arrays.toString(Arrays.copyOf(arr, Math.min(arr.length, 20))));
        System.out.println(tracker);
    }
}
