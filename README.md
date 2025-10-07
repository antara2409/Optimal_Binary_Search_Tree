# Optimal Binary Search Tree (OBST) - Java

This Java program constructs an OBST with minimal search cost given sorted keys and their success (`p`) and failure (`q`) probabilities.

## Features
- Uses dynamic programming for optimal cost calculation.
- Input: keys, success probabilities (`p`), failure probabilities (`q`).
- Output: minimum expected search cost.

## Usage
1. Compile: javac OBST.java OBSTTest.java
2. Run: java OBSTTest
3. Enter the number of keys, sorted keys, success probabilities, and failure probabilities.

## Complexity
- **Time:** O(n³) (in the worst case, due to three nested loops)
- **Space:** O(n²) (for the DP tables storing costs and roots)
