# 2256. Minimum Average Difference

**Difficulty:** Medium  
**Topics:** `Array`, `Prefix Sum`  
**Complexity:** time O(n), space O(1)

- **Write-up:** [yral.dev/leetcode/minimum-average-difference](https://yral.dev/leetcode/minimum-average-difference)
- **Problem:** [Minimum Average Difference on LeetCode](https://leetcode.com/problems/minimum-average-difference/)

## Idea

Every index needs the sum of the elements up to it and the sum of the elements after it. Once the total is known, a running prefix sum gives both in O(1) per index: the left sum is the prefix, and the right sum is `total - prefix`. One pass over the array then covers every index.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
