# 3561. Resulting String After Adjacent Removals

**Difficulty:** `Medium`  
**Language:** `Java`  
**Date Solved:** `2026-12-05`  

---

## Solution

See `Solution.java`

---

## AI Explanation

## Approach
The solution uses a `StringBuilder` to simulate the removal of adjacent characters that have an absolute difference in ASCII values of 1 or 25 (wrapping between 'a' and 'z'). Whenever a valid pair is deleted, the pointer `i` is shifted backwards to check for newly formed adjacent pairs created by the collapse.

## Time Complexity
**$O(N^2)$** — In the worst-case scenario (e.g., cascading deletions), the `deleteCharAt()` operation shifts characters within the `StringBuilder` in $O(N)$ time for each deletion, and up to $O(N)$ deletions can occur.

## Space Complexity
**$O(N)$** — A `StringBuilder` is used to store the modified string, which requires space proportional to the length of the input string $N$.

## Key Takeaway
**Index Rewind Strategy:** When performing cascading deletions where removing elements can create *new* adjacent pairs, resetting the pointer (`i -= 2` or `i--`) ensures that no newly formed combinations are skipped.

---

Generated automatically by LeetCode AutoSync AI.
