package algorithms;

import metrics.PerformanceTracker;

import java.util.Arrays;

public class MinHeap {
    int[] heap;
    int size;
    int capacity;
    PerformanceTracker tracker;

    public MinHeap(int capacity, PerformanceTracker tracker) {
        if (capacity <= 0) capacity = 10;
        this.capacity = capacity;
        this.heap = new int[this.capacity];
        this.size = 0;
        this.tracker = (tracker == null) ? new PerformanceTracker() : tracker;
    }

    public MinHeap(PerformanceTracker tracker) {
        this(10, tracker);
    }

    private int parent(int i) { return (i - 1) / 2; }
    private int left(int i) { return 2 * i + 1; }
    private int right(int i) { return 2 * i + 2; }

    private void ensureCapacity() {
        if (size < capacity) return;
        int newCap = capacity * 2;
        heap = Arrays.copyOf(heap, newCap);
        capacity = newCap;
    }

    private void swap(int i, int j) {
        tracker.incrementArrayAccesses(4); // чтения и записи
        int tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
        tracker.incrementSwaps();
    }

    public void insert(int key) {
        ensureCapacity();
        tracker.incrementArrayAccesses(1);
        heap[size] = key;
        int i = size;
        size++;

        while (i > 0) {
            int p = parent(i);
            tracker.incrementComparisons();
            tracker.incrementArrayAccesses(2);
            if (heap[p] > heap[i]) {
                swap(i, p);
                i = p;
            } else break;
        }
    }

    public int extractMin() {
        if (size <= 0) throw new IllegalStateException("Heap is empty");
        tracker.incrementArrayAccesses(1);
        int root = heap[0];
        tracker.incrementArrayAccesses(1);
        heap[0] = heap[size - 1];
        size--;
        heapifyDown(0);
        return root;
    }

    private void heapifyDown(int i) {
        while (true) {
            int l = left(i);
            int r = right(i);
            int smallest = i;

            if (l < size) {
                tracker.incrementComparisons();
                tracker.incrementArrayAccesses(1);
                if (heap[l] < heap[smallest]) smallest = l;
            }
            if (r < size) {
                tracker.incrementComparisons();
                tracker.incrementArrayAccesses(1);
                if (heap[r] < heap[smallest]) smallest = r;
            }

            if (smallest != i) {
                swap(i, smallest);
                i = smallest;
            } else break;
        }
    }

    public void decreaseKey(int index, int newValue) {
        if (index < 0 || index >= size) throw new IllegalArgumentException("Invalid index");
        tracker.incrementArrayAccesses(1);
        if (newValue > heap[index]) throw new IllegalArgumentException("New value is greater than current");
        heap[index] = newValue;

        while (index > 0) {
            int p = parent(index);
            tracker.incrementComparisons();
            tracker.incrementArrayAccesses(2);
            if (heap[p] > heap[index]) {
                swap(index, p);
                index = p;
            } else break;
        }
    }

    public static MinHeap merge(MinHeap h1, MinHeap h2) {
        PerformanceTracker tracker = (h1 != null && h1.tracker != null) ? h1.tracker :
                (h2 != null && h2.tracker != null) ? h2.tracker :
                        new PerformanceTracker();
        int newSize = (h1 == null ? 0 : h1.size) + (h2 == null ? 0 : h2.size);
        MinHeap merged = new MinHeap(Math.max(newSize, 1), tracker);

        int idx = 0;
        if (h1 != null) {
            for (int i = 0; i < h1.size; i++) {
                merged.heap[idx++] = h1.heap[i];
                tracker.incrementArrayAccesses(1);
            }
        }
        if (h2 != null) {
            for (int i = 0; i < h2.size; i++) {
                merged.heap[idx++] = h2.heap[i];
                tracker.incrementArrayAccesses(1);
            }
        }
        merged.size = idx;

        for (int i = merged.size / 2 - 1; i >= 0; i--) {
            merged.heapifyDown(i);
        }
        return merged;
    }

    public int getSize() {
        return size;
    }
}
