# 327. Count of Range Sum

**Difficulty:** Hard  
**Topics:** `Array`, `Binary Search`, `Divide and Conquer`, `Binary Indexed Tree`, `Segment Tree`  
**Complexity:** time O(n log^2 n), from a bisect per element per level, space O(n)

- **Write-up:** [yral.dev/leetcode/count-of-range-sum](https://yral.dev/leetcode/count-of-range-sum)
- **Problem:** [Count of Range Sum on LeetCode](https://leetcode.com/problems/count-of-range-sum/)

## Idea

With prefix sums `pre[0] = 0` and `pre[k] = nums[0] + ... + nums[k-1]`, every range sum is `S(i, j) = pre[j + 1] - pre[i]`. So the task is to count pairs `a < b` with `lower <= pre[b] - pre[a] <= upper`. Checking every pair is O(n²), too slow for 10^5.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
