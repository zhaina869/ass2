#  Assignment 2 — Pair 4 (Student A)

##  Project Description
This project implements a **Min-Heap (minimum heap)** data structure in **Java**.  
The Min-Heap allows efficient insertion and retrieval of the smallest element in a dataset.  
This implementation is part of the **Pair 4, Student A** assignment for Assignment 2.

---

##  Project Structure

---

##  Main Classes

### `MinHeap`
Implements core heap operations:
- `insert(int value)` — adds an element;
- `extractMin()` — removes and returns the smallest element;
- `decreaseKey(int index, int newValue)` — decreases the value at a given index;
- `merge(MinHeap h1, MinHeap h2)` — merges two heaps into one.

###  `PerformanceTracker`
Used to measure the performance of heap operations (such as the number of comparisons and swaps).

---

##  Tests

File: `MinHeapTest.java`  
Unit testing is done using **JUnit 5 (Jupiter)**.  
The following tests are included:
1. **testInsertExtract()** — verifies insertion and extraction operations.
2. **testDecreaseKey()** — checks that decreasing a key works correctly.
3. **testMerge()** — verifies merging of two heaps.

---
## Benchmark (CSV Export)

To run performance benchmarks and export results to a CSV file:

java -jar target/assignment2-heaps-1.0.0.jar --alg min --sizes 100,1000,10000 --trials 3 --out docs/performance-plots/heaps.csv

You can open the resulting CSV file in Excel or Google Sheets and create a time vs n plot (log scale optional).
##  Build and Run Instructions

###  Build the Project
```bash
mvn clean install
mvn clean install -U
mvn test

mvn exec:java
