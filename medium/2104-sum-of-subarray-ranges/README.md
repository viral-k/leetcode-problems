# 2104. Sum of Subarray Ranges

**Difficulty:** Medium  
**Topics:** `Array`, `Stack`, `Monotonic Stack`  
**Complexity:** time O(n), space O(n)

- **Write-up:** [yral.dev/leetcode/sum-of-subarray-ranges](https://yral.dev/leetcode/sum-of-subarray-ranges)
- **Problem:** [Sum of Subarray Ranges on LeetCode](https://leetcode.com/problems/sum-of-subarray-ranges/)

## Idea

Sum of ranges = Σ max(subarray) − Σ min(subarray), and the two sums can be computed separately. For each element, count the subarrays where it is the maximum. If its nearest greater element on the left is at `L` and on the right at `R`, then `nums[j]` is the max of exactly `(j − L) · (R − j)` subarrays, so it contributes `nums[j] · (j − L) · (R − j)`. Minimums work the same way with "smaller" in place of "greater".

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
