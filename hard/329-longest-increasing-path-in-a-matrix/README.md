# 329. Longest Increasing Path in a Matrix

**Difficulty:** Hard  
**Topics:** `Array`, `Dynamic Programming`, `Depth-First Search`, `Breadth-First Search`, `Graph`, `Topological Sort`, `Memoization`, `Matrix`  
**Complexity:** time O(m * n), space O(m * n)

- **Write-up:** [yral.dev/leetcode/longest-increasing-path-in-a-matrix](https://yral.dev/leetcode/longest-increasing-path-in-a-matrix)
- **Problem:** [Longest Increasing Path in a Matrix on LeetCode](https://leetcode.com/problems/longest-increasing-path-in-a-matrix/)

## Idea

Draw an edge from each cell to every neighbour with a larger value. Values strictly increase along edges, so there are no cycles, and the question becomes the longest path in a directed acyclic graph.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
