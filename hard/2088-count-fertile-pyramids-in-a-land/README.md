# 2088. Count Fertile Pyramids in a Land

**Difficulty:** Hard  
**Topics:** `Array`, `Dynamic Programming`, `Matrix`  
**Complexity:** time O(m * n), space O(n)

- **Write-up:** [yral.dev/leetcode/count-fertile-pyramids-in-a-land](https://yral.dev/leetcode/count-fertile-pyramids-in-a-land)
- **Problem:** [Count Fertile Pyramids in a Land on LeetCode](https://leetcode.com/problems/count-fertile-pyramids-in-a-land/)

## Idea

A pyramid of height `h` with its apex at `(r, c)` contains the pyramids of height `h - 1` with their apexes at the three cells under it, `(r + 1, c - 1)`, `(r + 1, c)` and `(r + 1, c + 1)`, plus the apex itself. Their union covers the whole shape, and nothing else is needed.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
