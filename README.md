# Experiment: Thread Priority in Java

## Aim
Write a Java program to set and demonstrate thread priority and observe its effect on thread execution order.

## Program Name
`m4q9.java`

## Description
This program demonstrates how to set different priorities for threads in Java using the `setPriority()` method.

Three threads are created:
- Low Priority Thread (Priority 1)
- Normal Priority Thread (Priority 5)
- High Priority Thread (Priority 10)

Each thread executes a loop and displays its name, priority, and execution count.

## Java Methods Used
- `setPriority()` – Sets the priority of a thread.
- `getPriority()` – Returns the priority of a thread.
- `start()` – Starts the execution of a thread.
- `run()` – Contains the thread's task.

## Thread Priority Values

| Priority | Value |
|---|---:|
| MIN_PRIORITY | 1 |
| NORM_PRIORITY | 5 |
| MAX_PRIORITY | 10 |

## How to Run

1. Compile the program:
   ```bash
   javac m4q9.java
   ```

2. Run the program:
   ```bash
   java m4q9
   ```

## Expected Output
The program displays three threads with different priorities and their execution counts.

**Note:** The execution order may change every time because thread priority does not guarantee execution order.

## Conclusion
Successfully implemented a Java program to set and demonstrate thread priorities using the `setPriority()` method and observed their effect on thread execution.
