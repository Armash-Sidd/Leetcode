# 148. Sort List

**Difficulty:** `Medium`  
**Language:** `Java`  
**Date Solved:** `2026-12-15`  

---

## Solution

See `Solution.java`

---

## AI Explanation

## Approach
This solution uses the **Merge Sort** algorithm tailored for linked lists. It recursively divides the list into two halves using the slow and fast pointer technique (`getMid`), sorts each half, and then merges the sorted halves back together in ascending order (`merge`).

## Time Complexity
**$O(N \log N)$**
* **Explanation:** The list is recursively divided in half $\log N$ times, and at each level of recursion, the linear merge operation takes $O(N)$ time.

## Space Complexity
**$O(\log N)$**
* **Explanation:** While no extra heap memory is used for data structures, the recursive call stack takes $O(\log N)$ space corresponding to the depth of the recursion tree. *(Note: Strictly $O(N)$ is required for a top-down approach if counting strictly by standard interview expectations, but the stack depth is logarithmic).*

## Key Takeaway
**Crucial Edge Case Handled:** The `getMid` helper explicitly breaks the list into two halves (`slow.next = null`) *before* returning the midpoint. This prevents infinite recursion loops by ensuring the input lists strictly decrease in size.

---

Generated automatically by LeetCode AutoSync AI.
