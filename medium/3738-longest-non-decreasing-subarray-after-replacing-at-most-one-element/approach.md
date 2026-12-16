# Approach

**Tags:** `Array`, `Dynamic Programming`

## Intuition

Fix the element we replace, `nums[i]`. The longest subarray through `i` uses the non-decreasing run that ends right before it and the run that starts right after it. The replacement value can be anything, so there are three options:

- **Extend the left run:** set `nums[i]` to the last value of the run ending at `i - 1`. Length `left[i - 1] + 1`.
- **Extend the right run:** set `nums[i]` to the first value of the run starting at `i + 1`. Length `right[i + 1] + 1`.
- **Join both runs:** this needs a value `v` with `nums[i - 1] <= v <= nums[i + 1]`, which exists exactly when `nums[i - 1] <= nums[i + 1]`. Length `left[i - 1] + 1 + right[i + 1]`.

Replacing an element in the middle of a run that is already non-decreasing never does better than extending that run, and extending is already one of the options above. So checking these three per index covers every case, including doing no replacement at all.

## Approach

1. `left[i]`: length of the non-decreasing run ending at `i`, from a left-to-right pass.
2. `right[i]`: length of the run starting at `i`, from a right-to-left pass.
3. For each `i`, take the best of the three options that apply (the first needs `i > 0`, the second needs `i < n - 1`, the join needs both and `nums[i - 1] <= nums[i + 1]`).
4. Start from 1, so `n = 1` returns 1.

## Complexity

- **Time:** O(n), three linear passes
- **Space:** O(n) for `left` and `right`

## Edge Cases

- `n = 1`: no neighbours, the answer is 1
- Already non-decreasing (example 2): extending the left run at the last index gives `left[n - 2] + 1 = n`
- Strictly decreasing (`[5, 4, 3, 2, 1]`): every run has length 1, and one replacement makes a pair, so the answer is 2
- A dip in the middle (`[1, 2, 0, 3, 4]`): `2 <= 3`, so replacing the 0 joins both runs into all 5
- A spike in the middle (`[1, 2, 5, 1, 3]`): joining fails because `2 > 1`, but replacing the second `1` with 5 extends the left run to `[1, 2, 5, 5]`, giving 4
- Alternating (`[-1, 1, -1, 1, ...]`): the answer is 4, from `[-1, 1, 1, 1]` around a replaced `-1`
- Values up to `10^9` are only compared, never added, so `int` is fine in Java
