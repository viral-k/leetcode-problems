# Approach

**Tags:** `Array`, `Prefix Sum`

## Intuition

Every index needs the sum of the elements up to it and the sum of the elements after it. Once the total is known, a running prefix sum gives both in O(1) per index: the left sum is the prefix, and the right sum is `total - prefix`. One pass over the array then covers every index.

## Approach

1. Compute `total`.
2. Sweep `i` from 0 to `n - 1` with a running `prefix`:
   - `left = prefix / (i + 1)`
   - `right = (total - prefix) / (n - i - 1)`, or 0 when `i = n - 1`
   - if `|left - right|` is smaller than the best so far, record `i`
3. Return the recorded index. Updating only on a strictly smaller value keeps the smallest index on ties.

## Complexity

- **Time:** O(n)
- **Space:** O(1)

## Edge Cases

- `n = 1`: the right side is empty, its average counts as 0, and the answer is 0 (example 2)
- The last index always has an empty right side. Dividing by `n - i - 1` there would divide by zero, so it needs its own branch.
- Ties: `[1, 1, 1]` gives 0 at indices 0 and 1 (and 1 at the last index), so the answer is 0
- Overflow: the total can reach `10^5 * 10^5 = 10^10`, past `int`, so Java uses `long`
- Rounding: values are non-negative, so integer division rounds down in both languages, matching the statement
