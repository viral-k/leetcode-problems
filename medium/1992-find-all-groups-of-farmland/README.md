# 1992. Find All Groups of Farmland

**Difficulty:** Medium  
**Topics:** `Array`, `Depth-First Search`, `Breadth-First Search`, `Matrix`  
**Complexity:** time O(m * n), space O(1) extra besides the output

- **Write-up:** [yral.dev/leetcode/find-all-groups-of-farmland](https://yral.dev/leetcode/find-all-groups-of-farmland)
- **Problem:** [Find All Groups of Farmland on LeetCode](https://leetcode.com/problems/find-all-groups-of-farmland/)

## Idea

A flood fill (DFS or BFS) works, but it ignores the strongest guarantee in the statement: every group is a rectangle, and no two groups touch. A rectangle is fixed by two corners, so there's no need to visit its inside at all.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
