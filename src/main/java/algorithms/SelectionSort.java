package algorithms;

import metrics.PerformanceTracker;

/**
 * Selection Sort implementation with basic optimization:
 * - Tracks comparisons, swaps, and array accesses using PerformanceTracker.
 * - Skips unnecessary swaps when the current element is already the minimum.
 *
 * Time Complexity:
 *  - Best: Ω(n^2)
 *  - Average: Θ(n^2)
 *  - Worst: O(n^2)
 *
 * Space Complexity:
 *  - O(1) (in-place sorting)
 */
public class SelectionSort {

    public static void sort(int[] arr, PerformanceTracker tracker) {
        if (arr == null || arr.length <= 1) return;

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                tracker.incrementComparisons();
                tracker.incrementArrayAccesses(2); // arr[j], arr[minIndex]

                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // swap only if needed
            if (minIndex != i) {
                swap(arr, i, minIndex, tracker);
            }
        }
    }

    private static void swap(int[] arr, int i, int j, PerformanceTracker tracker) {
        tracker.incrementSwaps();
        tracker.incrementArrayAccesses(4); // read+write arr[i], arr[j]
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
