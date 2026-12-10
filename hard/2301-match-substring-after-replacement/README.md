# 2301. Match Substring After Replacement

**Difficulty:** Hard  
**Topics:** `Array`, `Hash Table`, `String`, `String Matching`, `Bit Manipulation`  
**Complexity:** time O(n * m / w + k * m / w), space O(sigma * m / w)

- **Write-up:** [yral.dev/leetcode/match-substring-after-replacement](https://yral.dev/leetcode/match-substring-after-replacement)
- **Problem:** [Match Substring After Replacement on LeetCode](https://leetcode.com/problems/match-substring-after-replacement/)

## Idea

Each mapping only ever applies to a character of `sub`, and each position is replaced at most once. So position `j` of `sub` matches a character `c` of `s` exactly when `c == sub[j]` or `sub[j] -> c` is a mapping. The replacements at different positions don't interact, which makes this plain pattern matching where each pattern position accepts a set of characters.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
