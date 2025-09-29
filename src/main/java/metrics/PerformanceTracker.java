package metrics;

/**
 * Tracks performance metrics for algorithm analysis.
 * Counts comparisons, swaps, and array accesses.
 */
public class PerformanceTracker {
    private long comparisons = 0;
    private long swaps = 0;
    private long arrayAccesses = 0;

    public void incrementComparisons() { comparisons++; }
    public void incrementSwaps() { swaps++; }
    public void incrementArrayAccesses(int count) { arrayAccesses += count; }

    public long getComparisons() { return comparisons; }
    public long getSwaps() { return swaps; }
    public long getArrayAccesses() { return arrayAccesses; }

    public void reset() {
        comparisons = 0;
        swaps = 0;
        arrayAccesses = 0;
    }

    @Override
    public String toString() {
        return String.format("Comparisons: %d, Swaps: %d, ArrayAccesses: %d",
                comparisons, swaps, arrayAccesses);
    }
}
