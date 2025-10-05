package cli;

import algorithms.SelectionSort;
import metrics.PerformanceTracker;
import java.util.Random;

public class BenchmarkRunner {

    public static void main(String[] args) {
        int[] sizes = {100, 1000, 10000};
        Random rand = new Random();

        for (int n : sizes) {
            int[] arr = rand.ints(n, 0, 100000).toArray();
            PerformanceTracker tracker = new PerformanceTracker();
            SelectionSort sorter = new SelectionSort(tracker);

            long start = System.nanoTime();
            sorter.sort(arr);
            long end = System.nanoTime();

            System.out.println("n = " + n + ", time = " + (end - start) / 1e6 + " ms");
            tracker.printMetrics();
            System.out.println("---------------------------");
        }
    }
}
