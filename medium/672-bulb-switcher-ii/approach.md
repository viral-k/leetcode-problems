# Approach

**Tags:** `Math`, `Bit Manipulation`, `Depth-First Search`, `Breadth-First Search`

## Intuition

Every button is a flip, so pressing it twice changes nothing, and the order of presses doesn't matter. The final state only depends on which buttons were pressed an odd number of times. That's one of 16 subsets, whatever `presses` is.

The bulbs also repeat. Whether label `j` is flipped by a button depends only on `j mod 2` (buttons 2 and 3) and `j mod 3` (button 4), so bulb `j` always matches bulb `j + 6`. Within one period, bulbs 4 to 6 follow from the first three, with `bᵢ` meaning button `i` was pressed an odd number of times:

- bulb 1 flips by `b1 ^ b3 ^ b4`, bulb 2 by `b1 ^ b2`, bulb 3 by `b1 ^ b3`
- bulb 5 by `b1 ^ b3` (same as bulb 3), bulb 6 by `b1 ^ b2` (same as bulb 2)
- bulb 4 by `b1 ^ b2 ^ b4`, which is bulb 1 ^ bulb 2 ^ bulb 3

So two subsets give the same room exactly when they give the same first `min(n, 3)` bulbs.

## Approach

1. Loop over the 16 subsets as 4-bit masks.
2. A subset of size `s` can be the odd-pressed set after exactly `presses` presses when `s ≤ presses` and `s ≡ presses (mod 2)`: press each button in it once, then spend the rest in pairs on any button. A size of the wrong parity is impossible, because each press changes the size of the odd-pressed set by one.
3. For each allowed subset, build the states of bulbs 1 to `min(n, 3)` and put them in a set.
4. Return the size of the set.

Example 3, `n = 3, presses = 1`: the allowed subsets are the four single buttons, and they give four different patterns, so the answer is 4.

## Complexity

- **Time:** O(1), at most 16 subsets times 3 bulbs
- **Space:** O(1)

## Edge Cases

- `presses = 0`: only the empty subset is allowed, so the answer is 1 (all on) for any `n`.
- `n = 1`: bulb 1 can only be on or off, so the answer is at most 2 (2 once `presses ≥ 1`).
- `n = 2`: at most 4 states. With `presses = 1` only 3 are reachable (example 2), since a single press can't leave both bulbs on.
- `n ≥ 3, presses = 2`: 7 states. Every subset of size 0 or 2 is allowed, and buttons 2 + 3 gives the same room as button 1 alone, which isn't allowed here.
- `n ≥ 3, presses ≥ 3`: all 8 patterns of the first three bulbs appear.
- Large `presses` (up to 1000) or `n` (up to 1000) change nothing: only the parity of `presses`, and whether it's below 3, matters.
