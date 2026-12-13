# 321. Create Maximum Number

**Difficulty:** Hard  
**Topics:** `Array`, `Two Pointers`, `Stack`, `Greedy`, `Monotonic Stack`  
**Complexity:** time O(k * (m + n + k^2)) worst case, far less in practice, space O(m + n + k)

- **Write-up:** [yral.dev/leetcode/create-maximum-number](https://yral.dev/leetcode/create-maximum-number)
- **Problem:** [Create Maximum Number on LeetCode](https://leetcode.com/problems/create-maximum-number/)

## Idea

The answer uses some `t` digits from `nums1` and `k - t` from `nums2`. Once the split `t` is fixed, the problem breaks into two easier ones:

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
