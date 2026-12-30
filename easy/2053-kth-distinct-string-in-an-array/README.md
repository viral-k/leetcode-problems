# 2053. Kth Distinct String in an Array

**Difficulty:** Easy  
**Topics:** `Array`, `Hash Table`, `String`, `Counting`  
**Complexity:** time O(n * L), space O(n * L)

- **Write-up:** [yral.dev/leetcode/kth-distinct-string-in-an-array](https://yral.dev/leetcode/kth-distinct-string-in-an-array)
- **Problem:** [Kth Distinct String in an Array on LeetCode](https://leetcode.com/problems/kth-distinct-string-in-an-array/)

## Idea

Whether a string is distinct depends on the whole array, since a later copy can rule out an earlier one, so one pass can't decide it on the fly. Count first, then walk the array in order and pick out the strings with a count of 1. The `k`th of those is the answer.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
