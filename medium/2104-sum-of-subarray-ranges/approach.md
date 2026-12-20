# Approach

**Tags:** `Array`, `Stack`, `Monotonic Stack`

## Intuition

Sum of ranges = Σ max(subarray) − Σ min(subarray), and the two sums can be computed separately. For each element, count the subarrays where it is the maximum. If its nearest greater element on the left is at `L` and on the right at `R`, then `nums[j]` is the max of exactly `(j − L) · (R − j)` subarrays, so it contributes `nums[j] · (j − L) · (R − j)`. Minimums work the same way with "smaller" in place of "greater".

A monotonic stack finds both boundaries in one pass. When `j` is popped by index `i`, `i` is its right boundary and the new stack top is its left one.

## Approach

1. Define `sum_extreme(better)` that sweeps `i = 0..n`, with `i = n` as a sentinel that pops everything:
   - While the stack top `j` is not "better" than `nums[i]`, pop it. Its left boundary `k` is the new top (or `-1`), and it adds `nums[j] · (j − k) · (i − j)`.
   - Push `i`.
2. Answer = (the sweep for maximums) − (the sweep for minimums).

**Ties:** pop when `nums[j] <= nums[i]` for maximums and `nums[j] >= nums[i]` for minimums. Equal values then have a strict boundary on one side and a loose one on the other. Each subarray is credited to exactly one of its equal extremes, so nothing is double-counted.

This meets the follow-up's O(n). The plain O(n²) solution, which extends every start index and tracks a running min and max, also passes at `n = 1000`.

## Complexity

- **Time:** O(n)
- **Space:** O(n)

## Edge Cases

- Single element: the range is 0
- Equal values (example 2, `[1,3,3]`): handled by the strict/loose tie rule
- Negative values (example 3): the formula doesn't depend on sign
- Magnitude: each term reaches about `10^9 · 10^6 = 10^15`, so Java uses `long`
