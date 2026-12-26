# Approach

**Tags:** `Array`, `Hash Table`, `Sorting`, `Simulation`

## Intuition

Each entry flips one bulb, so a bulb ends up on exactly when its number appears an odd number of times. There are only 100 bulbs, so a fixed array of flags is enough. Reading that array from bulb 1 to bulb 100 gives the answer already sorted, so there's nothing to sort.

## Approach

1. Make `on`, 101 flags all `false` (index 0 unused).
2. For each `b` in `bulbs`, flip `on[b]`.
3. Walk `b` from 1 to 100 and collect every `b` with `on[b]` set.

Example 1, `[10,30,20,10]`: bulb 10 flips twice and ends off, bulbs 20 and 30 flip once each, so the answer is `[20,30]`.

## Complexity

- **Time:** O(n + 100), with n = `len(bulbs)`
- **Space:** O(100) for the flags, plus the output

## Edge Cases

- Every bulb toggled an even number of times (example 2, `[100,100]`): the answer is an empty list.
- A single entry: that bulb is on, e.g. `[1]` gives `[1]`.
- One bulb repeated an odd number of times, e.g. `[7,7,7]`: it ends on, `[7]`.
- Input in descending order, e.g. `[100,50,1]`: the output still has to be ascending, which the walk from 1 to 100 gives for free.
- Bulbs 1 and 100: the array has 101 slots so both ends fit.
