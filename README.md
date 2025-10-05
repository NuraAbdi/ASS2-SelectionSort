# Assignment 2 – Algorithmic Analysis and Peer Code Review

## 📌 Student Implementation: Selection Sort (with Performance Tracking)

### 🧩 Overview
This project is part of the *Algorithmic Analysis and Peer Code Review* assignment.  
The goal is to implement a **Selection Sort** algorithm with integrated performance metrics  
and analyze algorithmic complexity through both theoretical and empirical approaches.

---

### 🧮 Algorithm Description
**Selection Sort** is a simple comparison-based sorting algorithm.  
It repeatedly finds the minimum element from the unsorted portion of the array and moves it to the front.

#### Steps:
1. Find the smallest element in the unsorted part.
2. Swap it with the first unsorted element.
3. Repeat until the array is sorted.

---

### ⚙️ Complexity Analysis

| Case | Time Complexity | Space Complexity | Description |
|------|-----------------|------------------|--------------|
| Best | Ω(n²) | O(1) | Even for sorted arrays, comparisons are still made |
| Average | Θ(n²) | O(1) | On average, Selection Sort performs n²/2 comparisons |
| Worst | O(n²) | O(1) | For reverse-sorted arrays, still performs all comparisons |
| Stability | ❌ Not Stable | Elements with equal values may be reordered |

---

### 🧠 Performance Metrics
The implementation tracks:
- Number of **comparisons**
- Number of **swaps**
- Number of **array accesses**

These metrics are printed during benchmarking to help analyze algorithmic behavior.

---

### 🧪 Testing
Unit tests are written using **JUnit 5** and cover:
- Empty arrays
- Single-element arrays
- Random data arrays
- Duplicate values

Command to run tests:
```bash
mvn test
🚀 Benchmark Runner
The CLI (BenchmarkRunner.java) runs benchmarks on input sizes 100, 1000, and 10000.
It measures execution time (in milliseconds) and prints operation metrics.

Example run:

mvn exec:java -Dexec.mainClass="cli.BenchmarkRunner"
Output sample:

n = 1000, time = 5.32 ms
Comparisons: 499500
Swaps: 999
Array Accesses: 1000000
---------------------------
📊 Repository Structure
assignment2-selectionsort/
├── src/
│   ├── main/java/
│   │   ├── algorithms/SelectionSort.java
│   │   ├── metrics/PerformanceTracker.java
│   │   └── cli/BenchmarkRunner.java
│   └── test/java/
│       └── algorithms/SelectionSortTest.java
├── docs/
│   └── analysis-report.pdf
├── README.md
└── pom.xml
🧾 Author
Student B: Nurbakyt Abdikasym
Algorithm implemented: Selection Sort (optimized with early termination)
Course: Data Structures & Algorithms – Assignment 2
Instructor: Nursultan Khaimuldin
Date: October 2025  