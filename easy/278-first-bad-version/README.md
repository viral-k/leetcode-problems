# 278. First Bad Version

**Difficulty:** Easy  
**Topics:** `Binary Search`  
**Complexity:** time O(log n), space O(1)

- **Write-up:** [yral.dev/leetcode/first-bad-version](https://yral.dev/leetcode/first-bad-version)
- **Problem:** [First Bad Version on LeetCode](https://leetcode.com/problems/first-bad-version/)

## Idea

The versions look like `good, good, …, good, bad, bad, …, bad`. `isBadVersion` is monotone, so the first bad version is the boundary of a sorted predicate, which binary search finds in about `log₂ n` calls. That is the fewest possible in the worst case, since each call gives one bit of information.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
