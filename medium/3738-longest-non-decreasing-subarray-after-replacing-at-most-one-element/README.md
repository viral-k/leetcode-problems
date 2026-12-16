# 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element

**Difficulty:** Medium  
**Topics:** `Array`, `Dynamic Programming`  
**Complexity:** time O(n), space O(n)

- **Write-up:** [yral.dev/leetcode/longest-non-decreasing-subarray-after-replacing-at-most-one-element](https://yral.dev/leetcode/longest-non-decreasing-subarray-after-replacing-at-most-one-element)
- **Problem:** [Longest Non-Decreasing Subarray After Replacing at Most One Element on LeetCode](https://leetcode.com/problems/longest-non-decreasing-subarray-after-replacing-at-most-one-element/)

## Idea

Fix the element we replace, `nums[i]`. The longest subarray through `i` uses the non-decreasing run that ends right before it and the run that starts right after it. The replacement value can be anything, so there are three options:

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
