# 3884. First Matching Character from Both Ends

**Difficulty:** Easy  
**Topics:** `Two Pointers`, `String`  
**Complexity:** time O(n), space O(1)

- **Write-up:** [yral.dev/leetcode/first-matching-character-from-both-ends](https://yral.dev/leetcode/first-matching-character-from-both-ends)
- **Problem:** [First Matching Character from Both Ends on LeetCode](https://leetcode.com/problems/first-matching-character-from-both-ends/)

## Idea

Check the positions one by one, starting at `i = 0`, comparing `s[i]` with its mirror `s[n - 1 - i]`. The first match is the answer.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
