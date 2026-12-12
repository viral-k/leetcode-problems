# 3732. Maximum Product of Three Elements After One Replacement

**Difficulty:** Medium  
**Topics:** `Array`, `Math`, `Greedy`, `Sorting`  
**Complexity:** time O(n), space O(1)

- **Write-up:** [yral.dev/leetcode/maximum-product-of-three-elements-after-one-replacement](https://yral.dev/leetcode/maximum-product-of-three-elements-after-one-replacement)
- **Problem:** [Maximum Product of Three Elements After One Replacement on LeetCode](https://leetcode.com/problems/maximum-product-of-three-elements-after-one-replacement/)

## Idea

Every value, original or replaced, has absolute value at most 10^5. So any product of three elements is at most `|a| * |b| * 10^5`, where `|a|` and `|b|` are the two largest absolute values in `nums`.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
