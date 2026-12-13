# 1844. Replace All Digits with Characters

**Difficulty:** `Hard`  
**Language:** `Java`  
**Date Solved:** `2026-12-13`  

---

## Solution

See `Solution.java`

---

## AI Explanation

## Approach
The algorithm converts the input string into a mutable character array to optimize in-place modifications. It then iterates through the array with a step of 2, starting from index 1, shifting each digit character to its corresponding alphabet character by adding its numeric value to the preceding character. Finally, it constructs and returns a new string from the modified array.

## Time Complexity
**O(N)**, where *N* is the length of the string. The algorithm iterates through the character array a single time, performing constant-time operations for each shift.

## Space Complexity
**O(N)**, required to store the character array and the newly constructed output string,

---

Generated automatically by LeetCode AutoSync AI.
