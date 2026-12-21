# 1961. Check If String Is a Prefix of Array

**Difficulty:** Easy  
**Topics:** `Array`, `Two Pointers`, `String`  
**Complexity:** time O(|s|), space O(1)

- **Write-up:** [yral.dev/leetcode/check-if-string-is-a-prefix-of-array](https://yral.dev/leetcode/check-if-string-is-a-prefix-of-array)
- **Problem:** [Check If String Is a Prefix of Array on LeetCode](https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/)

## Idea

The words have to be used in order, starting from the first, and each one in full. So there's nothing to choose: walk through `s` and check that each word sits exactly where the previous one ended. The answer is `true` only if some word ends exactly at the end of `s`.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
