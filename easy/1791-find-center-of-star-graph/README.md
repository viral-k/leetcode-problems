# 1791. Find Center of Star Graph

**Difficulty:** Easy  
**Topics:** `Graph`  
**Complexity:** time O(1), space O(1)

- **Write-up:** [yral.dev/leetcode/find-center-of-star-graph](https://yral.dev/leetcode/find-center-of-star-graph)
- **Problem:** [Find Center of Star Graph on LeetCode](https://leetcode.com/problems/find-center-of-star-graph/)

## Idea

The center of a star is on **every** edge, and no other node is on more than one. So any two edges share exactly one node, the center. Looking at the first two edges is enough, and the rest of the input doesn't need to be read.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
