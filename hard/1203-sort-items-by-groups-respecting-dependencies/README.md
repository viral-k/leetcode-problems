# 1203. Sort Items by Groups Respecting Dependencies

**Difficulty:** Hard  
**Topics:** `Depth-First Search`, `Breadth-First Search`, `Topological Sort`  
**Complexity:** time O(n + m + E), E = total length of beforeItems, space O(n + m + E)

- **Write-up:** [yral.dev/leetcode/sort-items-by-groups-respecting-dependencies](https://yral.dev/leetcode/sort-items-by-groups-respecting-dependencies)
- **Problem:** [Sort Items by Groups Respecting Dependencies on LeetCode](https://leetcode.com/problems/sort-items-by-groups-respecting-dependencies/)

## Idea

There are two orderings to find. Inside a group, items have to follow their dependencies. Between groups, each group is one contiguous block, so a dependency from an item in group A to an item in group B forces block A before block B.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
