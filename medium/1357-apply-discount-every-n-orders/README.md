# 1357. Apply Discount Every n Orders

**Difficulty:** Medium  
**Topics:** `Array`, `Hash Table`, `Design`  
**Complexity:** time O(m) to build, O(k) per getBill for k items, space O(1) beyond the input (price table of size 201)

- **Write-up:** [yral.dev/leetcode/apply-discount-every-n-orders](https://yral.dev/leetcode/apply-discount-every-n-orders)
- **Problem:** [Apply Discount Every n Orders on LeetCode](https://leetcode.com/problems/apply-discount-every-n-orders/)

## Idea

This is bookkeeping. Each bill needs a price lookup for every product on it, and something has to know which customer is the `n`-th.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
