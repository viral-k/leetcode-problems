# 3561. Resulting String After Adjacent Removals

**Difficulty:** Medium  
**Topics:** `String`, `Stack`, `Simulation`  
**Complexity:** time O(n), space O(n)

- **Write-up:** [yral.dev/leetcode/resulting-string-after-adjacent-removals](https://yral.dev/leetcode/resulting-string-after-adjacent-removals)
- **Problem:** [Resulting String After Adjacent Removals on LeetCode](https://leetcode.com/problems/resulting-string-after-adjacent-removals/)

## Idea

This is bracket matching. Scan left to right and keep the characters that survive so far on a stack. The stack never holds an adjacent consecutive pair, because any such pair would already have been removed. So the only new pair a character can form is with the stack's top.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
