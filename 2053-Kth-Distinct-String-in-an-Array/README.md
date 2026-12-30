# 2053. Kth Distinct String in an Array

**Difficulty:** `Hard`  
**Language:** `Java`  
**Date Solved:** `2026-12-30`  

---

## Solution

See `Solution.java`

---

## AI Explanation

## Approach
This solution uses a two-pass strategy with a `HashMap`. The first pass populates the map with the frequency of each string in the array, while the second pass iterates through the array again to find strings with a frequency of 1, counting them until the $k$-th distinct string is reached.

## Time Complexity
**$O(N)$**, where $N$ is the number of elements in the array `arr`. We iterate through the array twice—once to build the frequency map and once to find the $k$-th distinct element—with hash map lookups taking $O(1)$ average time.

## Space Complexity
**$O(N)$**, because in the worst-case scenario (where all strings are unique), the `HashMap` will store every string from the array.

## Key Takeaway
**Preserving Original Order:** By performing the second pass over the original array `arr` rather than the map's key set, the solution naturally preserves the original relative order of the elements, which is a core requirement for correctly identifying the $k$-th *distinct* string.

---

Generated automatically by LeetCode AutoSync AI.
