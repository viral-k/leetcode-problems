# 1201. Ugly Number III

**Difficulty:** Medium  
**Topics:** `Math`, `Binary Search`, `Combinatorics`, `Number Theory`  
**Complexity:** time O(log R) with R = 2 * 10^9, plus three gcds, space O(1)

- **Write-up:** [yral.dev/leetcode/ugly-number-iii](https://yral.dev/leetcode/ugly-number-iii)
- **Problem:** [Ugly Number III on LeetCode](https://leetcode.com/problems/ugly-number-iii/)

## Idea

Listing ugly numbers one at a time is hopeless when `n` is `10^9`. But counting how many are at most `x` is easy with inclusion-exclusion:

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
