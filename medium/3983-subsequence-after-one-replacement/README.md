# 3983. Subsequence After One Replacement

**Difficulty:** Medium  
**Topics:** `Two Pointers`, `String`  
**Complexity:** time O(n + m), space O(n)

- **Write-up:** [yral.dev/leetcode/subsequence-after-one-replacement](https://yral.dev/leetcode/subsequence-after-one-replacement)
- **Problem:** [Subsequence After One Replacement on LeetCode](https://leetcode.com/problems/subsequence-after-one-replacement/)

## Idea

Replacing `s[i]` with any letter turns that position into a wildcard that matches any single character of `t`. A wildcard matches everything the original letter matched, so "at most one replacement" is the same as "exactly one wildcard somewhere".

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
