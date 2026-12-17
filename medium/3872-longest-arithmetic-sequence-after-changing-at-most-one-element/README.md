# 3872. Longest Arithmetic Sequence After Changing at Most One Element

**Difficulty:** Medium  
**Topics:** `Array`, `Enumeration`  
**Complexity:** time O(n), space O(n)

- **Write-up:** [yral.dev/leetcode/longest-arithmetic-sequence-after-changing-at-most-one-element](https://yral.dev/leetcode/longest-arithmetic-sequence-after-changing-at-most-one-element)
- **Problem:** [Longest Arithmetic Sequence After Changing at Most One Element on LeetCode](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/)

## Idea

Look at the differences `d[k] = nums[k + 1] - nums[k]` instead of the values. A subarray of `k` elements is arithmetic exactly when it covers `k - 1` equal differences in a row. So group the differences into runs of equal value, each with a value and a length.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
