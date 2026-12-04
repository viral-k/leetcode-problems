# Approach

**Tags:** `Two Pointers`, `String`

## Intuition

Check the positions one by one, starting at `i = 0`, comparing `s[i]` with its mirror `s[n - 1 - i]`. The first match is the answer.

Indices `i` and `n - 1 - i` compare the same pair of characters, so anything found in the second half was already seen in the first half at a smaller index. That means only the first `ceil(n / 2)` indices need checking.

## Approach

1. For `i` from 0 to `(n + 1) / 2 - 1`, return `i` if `s[i] == s[n - 1 - i]`.
2. If nothing matched, return -1.

## Complexity

- **Time:** O(n), at most `ceil(n / 2)` comparisons
- **Space:** O(1)

## Edge Cases

- Odd length: the middle index is compared with itself, so the answer is never -1 (example 2)
- `n = 1`: the answer is 0
- Even length with no mirrored match (example 3): -1
- A palindrome: the answer is 0
- The loop must include the middle index for odd `n`. Stopping at `n / 2` would miss it.
