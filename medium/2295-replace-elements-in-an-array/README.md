# 2295. Replace Elements in an Array

**Difficulty:** Medium  
**Topics:** `Array`, `Hash Table`, `Simulation`  
**Complexity:** time O(n + m), space O(n)

- **Write-up:** [yral.dev/leetcode/replace-elements-in-an-array](https://yral.dev/leetcode/replace-elements-in-an-array)
- **Problem:** [Replace Elements in an Array on LeetCode](https://leetcode.com/problems/replace-elements-in-an-array/)

## Idea

Each operation names a value, not an index, so the slow part is finding where that value sits. Scanning for it costs O(n) per operation. Since the values stay distinct the whole time, a map from value to index finds it in O(1). When a value is replaced, its index moves to the new value's entry.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
