# 297. Serialize and Deserialize Binary Tree

**Difficulty:** Hard  
**Topics:** `String`, `Tree`, `Depth-First Search`, `Breadth-First Search`, `Design`, `Binary Tree`  
**Complexity:** time O(n) for both serialize and deserialize, space O(n)

- **Write-up:** [yral.dev/leetcode/serialize-and-deserialize-binary-tree](https://yral.dev/leetcode/serialize-and-deserialize-binary-tree)
- **Problem:** [Serialize and Deserialize Binary Tree on LeetCode](https://leetcode.com/problems/serialize-and-deserialize-binary-tree/)

## Idea

A list of values alone can't rebuild a tree, because different shapes give the same values. Writing a marker for every missing child fixes that: once each node's two child slots are recorded, the shape is fixed.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
