# 335. Self Crossing

**Difficulty:** Hard  
**Topics:** `Array`, `Math`, `Geometry`  
**Complexity:** time O(n), space O(1)

- **Write-up:** [yral.dev/leetcode/self-crossing](https://yral.dev/leetcode/self-crossing)
- **Problem:** [Self Crossing on LeetCode](https://leetcode.com/problems/self-crossing/)

## Idea

The path always turns left, so it is a spiral. A spiral that never crosses itself either keeps growing outward, keeps shrinking inward, or grows for a while and then shrinks. Once it is shrinking, the new move is boxed in by the last few moves, and it can only hit something nearby.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
