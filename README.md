# College Canteen Menu Tracker (CS 1102 Unit 3)

A Java console application implementing exception handling (`try-catch-finally`), 1D and 2D array manipulation with bounds checking, linear search, and bubble sort for a college canteen daily price tracker.

## Features
- **Q1 (Exception Handling):** Prompts for item count `n` and `n` Day 1 integer prices using `try-catch-finally` blocks, re-prompting only invalid entries and printing `"Input attempt finished."` after every attempt.
- **Q2 (Arrays & 2D Table):** Computes Day 1 `Minimum`, `Maximum`, and `Average` prices, stores prices in a `3 x n` 2D array (`pricesByDay`), supports bounds-checked cell updates, and copies row 0 into a separate 1D array (`DayOne`).
- **Q3 (Searching & Sorting):** Performs linear search on `DayOne` (reporting all matching indices or `"not found"`) and sorts `DayOne` in ascending order using bubble sort while tracking the total swap count.

## How to Run
```bash
javac MenuTracker.java
java MenuTracker
```
