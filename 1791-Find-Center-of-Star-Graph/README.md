# 1791. Find Center of Star Graph

**Difficulty:** `Easy`  
**Language:** `Java`  
**Date Solved:** `2026-12-31`  

---

## Solution

See `Solution.java`

---

## AI Explanation

## Approach
The algorithm exploits the definition of a star graph, where the center node is connected to every other node. By comparing the nodes of the first edge with the nodes of the second edge, the shared node is immediately identified as the center since it must appear in both edges.

## Time Complexity
**$O(1)$**: The solution only accesses the first two edges with a constant number of comparisons, executing in absolute constant time regardless of the total number of nodes.

## Space Complexity
**$O(1)$**: No extra memory or data structures are allocated; variables are processed entirely in place.

## Key Takeaway
**Interview Tip:** When analyzing graph problems, always look for structural guarantees (like the star graph definition) that allow you to bypass full traversal and solve the problem in $O(1)$ time by examining just a fraction of the input.

---

Generated automatically by LeetCode AutoSync AI.
