# 1844. Replace All Digits with Characters

**Difficulty:** Easy  
**Topics:** `String`  
**Complexity:** time O(n), space O(n)

- **Write-up:** [yral.dev/leetcode/replace-all-digits-with-characters](https://yral.dev/leetcode/replace-all-digits-with-characters)
- **Problem:** [Replace All Digits with Characters on LeetCode](https://leetcode.com/problems/replace-all-digits-with-characters/)

## Idea

Letters sit at even indices and digits at odd ones, so each digit's partner is the letter just before it. `shift(c, x)` is character arithmetic: add `x` to the character code of `c`. The problem guarantees the result never passes `'z'`, so there's no wraparound.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
