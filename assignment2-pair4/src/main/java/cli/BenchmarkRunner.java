package cli;

import algorithms.MinHeap;
import metrics.PerformanceTracker;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class BenchmarkRunner {
    public static void main(String[] args) {
        int[] sizes = {100, 1000, 5000, 10000, 20000};
        Random rnd = new Random(42);

        String csvFile = "results.csv";

        try (PrintWriter out = new PrintWriter(new FileWriter(csvFile))) {
            out.println("n,ms,comparisons,swaps,array_accesses");
            for (int n : sizes) {
                PerformanceTracker tracker = new PerformanceTracker();
                MinHeap heap = new MinHeap(n, tracker);

                tracker.start();
                for (int i = 0; i < n; i++) {
                    heap.insert(rnd.nextInt(1_000_000));
                }
                tracker.stop();

                System.out.println("n=" + n);
                System.out.println("time(ms)=" + tracker.getExecutionTimeMillis());
                System.out.println(tracker.toString());
                System.out.println("---------------------");

                out.printf("%d,%d,%d,%d,%d%n",
                        n,
                        tracker.getExecutionTimeMillis(),
                        tracker.getComparisons(),
                        tracker.getSwaps(),
                        tracker.getArrayAccesses());
            }
            System.out.println("Results saved to " + csvFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
