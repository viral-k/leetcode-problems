# 1202. Smallest String with Swaps

**Difficulty:** Medium  
**Topics:** `Array`, `Hash Table`, `String`, `Union Find`, `Sorting`  
**Complexity:** time O((n + m) α(n) + 26n), space O(n)

- **Write-up:** [yral.dev/leetcode/smallest-string-with-swaps](https://yral.dev/leetcode/smallest-string-with-swaps)
- **Problem:** [Smallest String with Swaps on LeetCode](https://leetcode.com/problems/smallest-string-with-swaps/)

## Idea

Swaps can be repeated as often as you like, so any two indices in the same connected component of the `pairs` graph can effectively trade characters. In fact any arrangement of a component's characters over its positions can be reached. Each component is therefore independent: put its letters in sorted order across its positions, smallest letter at the smallest index.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
