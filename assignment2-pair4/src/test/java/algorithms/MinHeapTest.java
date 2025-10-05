package algorithms;

import metrics.PerformanceTracker;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MinHeapTest {

    @Test
    void testInsertExtract() {
        PerformanceTracker tracker = new PerformanceTracker();
        MinHeap heap = new MinHeap(10, tracker);

        heap.insert(3);
        heap.insert(2);
        heap.insert(1);

        assertEquals(1, heap.extractMin());
        assertEquals(2, heap.extractMin());
        assertEquals(3, heap.extractMin());
    }

    @Test
    void testDecreaseKey() {
        PerformanceTracker tracker = new PerformanceTracker();
        MinHeap heap = new MinHeap(10, tracker);

        heap.insert(10);
        heap.insert(20);
        heap.insert(30);

        heap.decreaseKey(2, 5);
        assertEquals(5, heap.extractMin());
    }

    @Test
    void testMerge() {
        PerformanceTracker t1 = new PerformanceTracker();
        MinHeap h1 = new MinHeap(5, t1);
        h1.insert(1);
        h1.insert(3);

        PerformanceTracker t2 = new PerformanceTracker();
        MinHeap h2 = new MinHeap(5, t2);
        h2.insert(2);
        h2.insert(4);

        MinHeap merged = MinHeap.merge(h1, h2);

        assertEquals(1, merged.extractMin());
        assertEquals(2, merged.extractMin());
        assertEquals(3, merged.extractMin());
        assertEquals(4, merged.extractMin());
    }
}
