# 2262. Total Appeal of a String

**Difficulty:** Hard  
**Topics:** `Hash Table`, `String`, `Dynamic Programming`  
**Complexity:** time O(n), space O(σ), σ = 26

- **Write-up:** [yral.dev/leetcode/total-appeal-of-a-string](https://yral.dev/leetcode/total-appeal-of-a-string)
- **Problem:** [Total Appeal of a String on LeetCode](https://leetcode.com/problems/total-appeal-of-a-string/)

## Idea

Summing the appeal substring by substring is O(n²) substrings, too many for 10^5. Turn the sum around instead: ask how many substrings each character adds 1 to.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
