# 3530. Maximum Profit from Valid Topological Order in DAG

**Difficulty:** Hard  
**Topics:** `Array`, `Dynamic Programming`, `Bit Manipulation`, `Graph`, `Topological Sort`  
**Complexity:** time O(2^n * n), space O(2^n)

- **Write-up:** [yral.dev/leetcode/maximum-profit-from-valid-topological-order-in-dag](https://yral.dev/leetcode/maximum-profit-from-valid-topological-order-in-dag)
- **Problem:** [Maximum Profit from Valid Topological Order in DAG on LeetCode](https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/)

## Idea

Without edges the answer is easy: put higher scores later, i.e. sort ascending. Edges break that, and there's no greedy fix. Ordering jobs under precedence constraints to maximize a weighted sum of positions is the classic `1 | prec | Σ wⱼCⱼ` scheduling problem, which is NP-hard. The small `n ≤ 22` is the hint to go exponential, over subsets.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
