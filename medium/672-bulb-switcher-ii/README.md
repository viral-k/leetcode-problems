# 672. Bulb Switcher II

**Difficulty:** Medium  
**Topics:** `Math`, `Bit Manipulation`, `Depth-First Search`, `Breadth-First Search`  
**Complexity:** time O(1), space O(1)

- **Write-up:** [yral.dev/leetcode/bulb-switcher-ii](https://yral.dev/leetcode/bulb-switcher-ii)
- **Problem:** [Bulb Switcher II on LeetCode](https://leetcode.com/problems/bulb-switcher-ii/)

## Idea

Every button is a flip, so pressing it twice changes nothing, and the order of presses doesn't matter. The final state only depends on which buttons were pressed an odd number of times. That's one of 16 subsets, whatever `presses` is.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
