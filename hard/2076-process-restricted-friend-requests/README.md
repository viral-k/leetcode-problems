# 2076. Process Restricted Friend Requests

**Difficulty:** Hard  
**Topics:** `Union Find`, `Graph`, `Hash Set`  
**Complexity:** time O(n + (R + Q) log R), space O(n + R)

- **Write-up:** [yral.dev/leetcode/process-restricted-friend-requests](https://yral.dev/leetcode/process-restricted-friend-requests)
- **Problem:** [Process Restricted Friend Requests on LeetCode](https://leetcode.com/problems/process-restricted-friend-requests/)

## Idea

Friendship groups are connected components, so a request `(u, v)` merges their components. It's allowed unless the merged group would contain both ends of some restriction. Equivalently, it fails exactly when the two components are directly "banned" from each other, meaning some restriction has one person in each.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
