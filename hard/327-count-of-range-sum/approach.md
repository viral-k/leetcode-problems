# Approach

**Tags:** `Array`, `Binary Search`, `Divide and Conquer`, `Binary Indexed Tree`, `Segment Tree`

## Intuition

With prefix sums `pre[0] = 0` and `pre[k] = nums[0] + ... + nums[k-1]`, every range sum is `S(i, j) = pre[j + 1] - pre[i]`. So the task is to count pairs `a < b` with `lower <= pre[b] - pre[a] <= upper`. Checking every pair is O(n²), too slow for 10^5.

Merge sort counts this kind of pair efficiently. Split the prefix array in half. Pairs inside each half are counted recursively. For pairs that cross the middle, every left index comes before every right index, so the order inside each half no longer matters, only the values. Once both halves are sorted, each right value `p` needs the left values in `[p - upper, p - lower]`, which is a contiguous block of the sorted left half.

## Approach

1. Build `pre` of length `n + 1`, starting with 0.
2. `solve(lo, hi)` counts pairs inside `pre[lo:hi]` and leaves that slice sorted:
   - With at most one element, return 0.
   - Recurse on both halves, which also sorts them.
   - For each right value `p`, count the left values in `[p - upper, p - lower]`.
   - Merge the halves.
3. Return `solve(0, n + 1)`.

The cross count differs between the two languages:
- **Java** uses two pointers. As `p` increases, both window edges `p - upper` and `p - lower` only move right, so one sweep over the left half covers all of the right half.
- **Python** uses `bisect` for each right value and `sorted()` for the merge. Both run in C, and Timsort merges two sorted runs in linear time. This costs an extra log factor on paper but runs much faster than a Python-level pointer loop.

## Complexity

- **Time:** O(n log n) in Java. O(n log² n) in Python because of the bisects (about 0.25 s at n = 10^5).
- **Space:** O(n) for the prefix sums and the merge buffer. The recursion is only O(log n) deep.

## Edge Cases

- Overflow: prefix sums reach about `10^5 * 2^31 ≈ 2 * 10^14`, so Java uses `long`. The final count fits in `int` by the problem's guarantee.
- Many zeros: every range sums to 0. 65,535 zeros give 2,147,450,880 ranges, just under `2^31`, and the pointers handle the long runs of equal values
- `lower = upper`: the window is a single value, and duplicates on the left all count
- Extreme values (`-2^31` and `2^31 - 1`) with a small window: no range fits, and the answer is 0
- A single element: one range, counted only if `lower <= nums[0] <= upper`
- Pairs with `a = 0` are ranges that start at index 0. That's why `pre` needs its leading 0.
