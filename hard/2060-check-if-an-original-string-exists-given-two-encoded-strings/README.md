# 2060. Check if an Original String Exists Given Two Encoded Strings

**Difficulty:** Hard  
**Topics:** `String`, `Dynamic Programming`  
**Complexity:** time O(m * n * D / w), D = 2000 possible gaps, w = word size, space O(m * n * D / w)

- **Write-up:** [yral.dev/leetcode/check-if-an-original-string-exists-given-two-encoded-strings](https://yral.dev/leetcode/check-if-an-original-string-exists-given-two-encoded-strings)
- **Problem:** [Check if an Original String Exists Given Two Encoded Strings on LeetCode](https://leetcode.com/problems/check-if-an-original-string-exists-given-two-encoded-strings/)

## Idea

Read both encoded strings from left to right and decode them side by side. A letter decodes to itself. A number `v` decodes to `v` unknown letters, which can be anything.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
