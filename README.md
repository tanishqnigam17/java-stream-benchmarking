# Java Stream API Performance Benchmark: Sequential vs. Parallel

## 📌 Overview
This repository contains a micro-benchmark testing the performance differences between Java's standard Sequential Streams and Parallel Streams. 

As part of my deep dive into Core and Advanced Java, I wanted to analyze how multi-threading impacts execution time under the hood when processing collections of data.

## ⚙️ The Experiment
The program generates a `List` of 10,000 random integers and performs a simple mapping and summing operation:
1. Multiplies each integer by 2.
2. Sums the total using `.mapToInt().sum()`.

I ran this exact operation twice: first using `.stream()` and then using `.parallelStream()`, measuring the execution time in milliseconds.

## 📊 The Results 
* **Sequential Stream Execution Time:** ~4ms
* **Parallel Stream Execution Time:** ~5ms

**Conclusion:** Counterintuitively, the Parallel Stream took slightly *longer* than the Sequential Stream. This experiment was a great hands-on lesson in **thread overhead**. Because the dataset is relatively small (10,000 records) and the operation is simple, the computational cost of splitting the workload across multiple threads and merging the results outweighed the benefits of parallel execution. 

It reinforced the concept that `parallelStream()` isn't a silver bullet for speed—it is a powerful tool that should be reserved for massive datasets or highly complex, CPU-intensive operations.

## 🛠️ Tech Stack
* **Language:** Java
* **Concepts Demonstrated:** Stream API, Multi-threading, Lambda Expressions, Performance Benchmarking.
