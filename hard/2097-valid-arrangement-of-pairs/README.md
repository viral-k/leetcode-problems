# 2097. Valid Arrangement of Pairs

**Difficulty:** Hard  
**Topics:** `Array`, `Depth-First Search`, `Graph`  
**Complexity:** time O(m) expected, space O(m)

- **Write-up:** [yral.dev/leetcode/valid-arrangement-of-pairs](https://yral.dev/leetcode/valid-arrangement-of-pairs)
- **Problem:** [Valid Arrangement of Pairs on LeetCode](https://leetcode.com/problems/valid-arrangement-of-pairs/)

## Idea

Treat each pair `[a, b]` as a directed edge `a → b`. A valid arrangement uses every edge exactly once, and each one starts where the previous one ended. That's an Eulerian path through the graph, and the problem guarantees one exists.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
