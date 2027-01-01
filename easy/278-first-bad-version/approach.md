# Approach

**Tags:** `Binary Search`

## Intuition

The versions look like `good, good, …, good, bad, bad, …, bad`. `isBadVersion` is monotone, so the first bad version is the boundary of a sorted predicate, which binary search finds in about `log₂ n` calls. That is the fewest possible in the worst case, since each call gives one bit of information.

## Approach

1. `lo = 1`, `hi = n`. The answer is always in `[lo, hi]`.
2. While `lo < hi`: let `mid = lo + (hi - lo) // 2`.
   - If `isBadVersion(mid)`, the answer is `mid` or earlier: `hi = mid`.
   - Otherwise it's after `mid`: `lo = mid + 1`.
3. Return `lo`.

Writing `mid` as `lo + (hi - lo) / 2` instead of `(lo + hi) / 2` matters in Java. `n` reaches `2^31 − 1`, so `lo + hi` would overflow `int`.

## Complexity

- **Time:** O(log n), about 31 API calls at most
- **Space:** O(1)

## Edge Cases

- `n = 1` (example 2): the loop never runs, so the answer is 1 with zero calls
- First version is bad (`bad = 1`): `hi` shrinks down to 1
- Last version is bad (`bad = n`): `lo` climbs up to `n`
- `n = 2^31 − 1`: no overflow, thanks to the `lo + (hi - lo) / 2` form
