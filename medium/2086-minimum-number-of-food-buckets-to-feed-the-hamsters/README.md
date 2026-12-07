# 2086. Minimum Number of Food Buckets to Feed the Hamsters

**Difficulty:** Medium  
**Topics:** `String`, `Dynamic Programming`, `Greedy`  
**Complexity:** time O(n), space O(1)

- **Write-up:** [yral.dev/leetcode/minimum-number-of-food-buckets-to-feed-the-hamsters](https://yral.dev/leetcode/minimum-number-of-food-buckets-to-feed-the-hamsters)
- **Problem:** [Minimum Number of Food Buckets to Feed the Hamsters on LeetCode](https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/)

## Idea

Go through the hamsters from left to right. When a hamster is reached, every hamster to its left has already been fed. If a bucket already sits on its left, it's fed too. Otherwise it needs a new bucket, at `i - 1` or `i + 1`.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
