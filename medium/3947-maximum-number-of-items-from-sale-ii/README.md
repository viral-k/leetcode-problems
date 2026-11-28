# 3947. Maximum Number of Items from Sale II

**Difficulty:** Medium  
**Topics:** `Array`, `Greedy`, `Sorting`  
**Complexity:** time O(n log n), space O(n)

- **Write-up:** [yral.dev/leetcode/maximum-number-of-items-from-sale-ii](https://yral.dev/leetcode/maximum-number-of-items-from-sale-ii)
- **Problem:** [Maximum Number of Items from Sale II on LeetCode](https://leetcode.com/problems/maximum-number-of-items-from-sale-ii/)

## Idea

Let `g_i` be the number of other items whose factor is a multiple of `factor_i`. Each purchased copy of `i` can claim one free copy, and each target `j` only once. So `k` copies of `i` bring in `min(k, g_i)` free copies, and the items don't interact at all.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
