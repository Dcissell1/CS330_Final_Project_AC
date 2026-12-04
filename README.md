# CS-330 Final Project: Insertion Sort vs. Merge Sort

Aidan Cissell

## Files

| File | Contents |
|---|---|
| `generator.java` | Builds a list of n unique random integers from 1 to 4n |
| `Sorter.java` | Interface: `long sort(int[] a)` returns the basic-operation count |
| `InsertionSort.java` | Insertion sort; counts the comparison `a[j] > v` |
| `MergeSort.java` | Merge sort; counts the comparison in the merge step |
| `Harness.java` | Warm-up, 30 trials per size, min/mean/max counts, best/worst lists, CPU and wall time |
| `Main.java` | Sets the list sizes and runs the harness for both sorts |

## Requirements

Java JDK 11 or newer (written and run with Java 21). Standard library only, no packages.

## Run

```
javac *.java
java Main
```

## Output

One table for insertion sort and one for merge sort, for list sizes 250, 500, 1000, 2000, 4000, 8000, 16000 and 32000.

| Column | Meaning |
|---|---|
| n | list size |
| min / mean / max | fewest, average and most comparisons over 30 random lists |
| best | comparisons on an already sorted list |
| worst | comparisons on a reverse-sorted list |
| cpu ms / wall ms | average CPU and wall-clock time per sort, in milliseconds |

The lists are random, so the numbers change slightly on each run, but the growth patterns stay the same.
