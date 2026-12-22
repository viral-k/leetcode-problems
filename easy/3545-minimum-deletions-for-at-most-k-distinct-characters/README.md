# 3545. Minimum Deletions for at Most K Distinct Characters

**Difficulty:** Easy  
**Topics:** `Hash Table`, `String`, `Greedy`, `Sorting`, `Counting`  
**Complexity:** time O(n + σ log σ), σ = 26, space O(σ)

- **Write-up:** [yral.dev/leetcode/minimum-deletions-for-at-most-k-distinct-characters](https://yral.dev/leetcode/minimum-deletions-for-at-most-k-distinct-characters)
- **Problem:** [Minimum Deletions for at Most K Distinct Characters on LeetCode](https://leetcode.com/problems/minimum-deletions-for-at-most-k-distinct-characters/)

## Idea

Deleting only some copies of a letter never helps: the letter is still there and still counts as distinct. So each letter is either kept in full or deleted in full.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
