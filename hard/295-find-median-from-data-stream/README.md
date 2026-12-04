# 295. Find Median from Data Stream

**Difficulty:** Hard  
**Topics:** `Two Pointers`, `Design`, `Sorting`, `Heap (Priority Queue)`  
**Complexity:** time O(log n) per addNum, O(1) per findMedian, space O(n)

- **Write-up:** [yral.dev/leetcode/find-median-from-data-stream](https://yral.dev/leetcode/find-median-from-data-stream)
- **Problem:** [Find Median from Data Stream on LeetCode](https://leetcode.com/problems/find-median-from-data-stream/)

## Idea

The median only depends on the one or two values in the middle. Split the numbers into a smaller half and a larger half, and the middle values are the largest of the small half and the smallest of the large half. Those are exactly the tops of a max-heap and a min-heap.

## Files

| File | Contents |
|------|----------|
| [approach.md](approach.md) | Intuition, approach, complexity, edge cases |
| [solution.py](solution.py) | Python solution |
| [solution.java](solution.java) | Java solution |
| [problem.md](problem.md) | Problem statement |
