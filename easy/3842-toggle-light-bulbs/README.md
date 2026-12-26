# 3842. Toggle Light Bulbs

**Difficulty:** Easy  
**Topics:** `Array`, `Hash Table`, `Sorting`, `Simulation`  
**Complexity:** time O(n + 100), space O(100)

- **Write-up:** [yral.dev/leetcode/toggle-light-bulbs](https://yral.dev/leetcode/toggle-light-bulbs)
- **Problem:** [Toggle Light Bulbs on LeetCode](https://leetcode.com/problems/toggle-light-bulbs/)

## Idea

Each entry flips one bulb, so a bulb ends up on exactly when its number appears an odd number of times. There are only 100 bulbs, so a fixed array of flags is enough. Reading that array from bulb 1 to bulb 100 gives the answer already sorted, so there's nothing to sort.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
