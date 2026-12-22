# Approach

**Tags:** `Hash Table`, `String`, `Greedy`, `Sorting`, `Counting`

## Intuition

Deleting only some copies of a letter never helps: the letter is still there and still counts as distinct. So each letter is either kept in full or deleted in full.

If the string has `d` distinct letters and `d > k`, exactly `d - k` of them must go. Deleting a letter costs its frequency, so the cheapest choice is the `d - k` least frequent letters, or equivalently, keep the `k` most frequent.

## Approach

1. Count each letter.
2. Sort the counts of the letters that appear.
3. Add up the smallest `max(0, d - k)` counts.

Java sorts all 26 counts, so the letters that appear end up in the last `d` slots. It then adds the slots from `26 - d` up to `26 - k`. When `k >= d` that range is empty and the answer is 0.

## Complexity

- **Time:** O(n + σ log σ), with σ = 26 letters
- **Space:** O(σ)

## Edge Cases

- `k >= d` (example 2): nothing to delete, the answer is 0. Since `k` can be as large as 16 and the string can have fewer distinct letters than that, the count of letters to drop is clamped at 0.
- Ties in frequency (example 1): any of the tied letters can go, and the total is the same
- One letter repeated: `d = 1 <= k`, so 0
- `k = 1`: keep only the most frequent letter, so the answer is `n` minus its count (example 3: `5 - 3 = 2`)
