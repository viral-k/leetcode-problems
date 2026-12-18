# 3500. Minimum Cost to Divide Array Into Subarrays

**Difficulty:** Hard  
**Topics:** `Array`, `Dynamic Programming`, `Prefix Sum`  
**Complexity:** time O(n), space O(n)

- **Write-up:** [yral.dev/leetcode/minimum-cost-to-divide-array-into-subarrays](https://yral.dev/leetcode/minimum-cost-to-divide-array-into-subarrays)
- **Problem:** [Minimum Cost to Divide Array Into Subarrays on LeetCode](https://leetcode.com/problems/minimum-cost-to-divide-array-into-subarrays/)

## Idea

Write `P` and `C` for the prefix sums of `nums` and `cost`. Subarray `i` covering `l..r` costs `(P[r + 1] + k · i) · (C[r + 1] - C[l])`. The `P` part depends only on where the subarray ends, but the `k · i` part depends on how many subarrays came before, which a plain DP over positions doesn't know.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
