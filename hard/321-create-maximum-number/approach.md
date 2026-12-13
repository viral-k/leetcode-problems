# Approach

**Tags:** `Array`, `Two Pointers`, `Stack`, `Greedy`, `Monotonic Stack`

## Intuition

The answer uses some `t` digits from `nums1` and `k - t` from `nums2`. Once the split `t` is fixed, the problem breaks into two easier ones:

1. The best `t` digits from one array, in order. A monotonic stack does this: drop a smaller digit whenever a larger one arrives and there are still digits to spare.
2. The best interleaving of two fixed sequences. Greedily take the larger head digit. On equal heads, take from the side whose remaining suffix is lexicographically larger, because that side has the better digits right behind the tie.

The best number for a split is built from the best pieces, so trying every valid split and keeping the largest result gives the answer.

## Approach

1. For each `t` from `max(0, k - n)` to `min(k, m)`:
   - `a = pick(nums1, t)`, `b = pick(nums2, k - t)`
   - `cand = merge(a, b)`, keep it if it beats the best so far
2. `pick(nums, t)`: allow `len(nums) - t` drops. For each digit, pop smaller digits off the stack while drops remain, then push it. Keep the first `t` entries.
3. `merge(a, b)`: at each step compare the suffixes `a[i:]` and `b[j:]` and take the head of the larger one. If one is a prefix of the other, the longer one counts as larger.

Python turns the digit arrays into strings, so the suffix slices and comparisons in `merge` run in C. Java compares suffixes with an index loop and no copying.

## Complexity

- **Time:** O(k · (m + n + k²)) in the worst case. Each split costs O(m + n) for the picks, and the merge makes `k` suffix comparisons of up to `k` digits each. The k² term only shows up with long runs of equal digits. The number of splits peaks near `k = 500` (`k = 1000` has just one), and the worst case I measured there, every digit 9 and 501 splits, takes about 40 ms in both Python and Java.
- **Space:** O(m + n + k)

## Edge Cases

- `k = m + n`: one split only, so every digit is used and only the merge matters (example 2)
- Equal heads in `merge` (example 2: both start with 6): taking from `[6, 7]` first gives `6, 7, 6, 0, 4`, while taking from `[6, 0, 4]` first gives `6, 6, 7, 0, 4`, which is smaller. Only the suffix comparison picks the right side.
- One side empty for a split (`t = 0` or `t = k`): `merge` copies the other side
- Splits that need more digits than an array has are skipped by the loop bounds
- All digits equal: every split gives the same number, and the long tie comparisons are the slowest case
- Zeros: an array can't start with 0, but zeros inside are fine and are the first digits the stack drops
