# Approach

**Tags:** `Array`, `Prefix Sum`, `Greedy`

## Intuition

Two separate questions: which positions are already lit, and how few new bulbs cover the rest.

The first is range marking. Each working bulb lights one interval, and adding `+1` at its start and `-1` just past its end in a difference array, then taking a prefix sum, gives every position's count of lights in O(n) total, however wide the intervals are.

The second is a covering problem where every new bulb covers exactly 3 consecutive positions (fewer at the ends). Take the leftmost dark position `p`. Some new bulb has to cover it, and the one reaching farthest right is the bulb at `p + 1`, which lights `p` to `p + 2`. Any other choice covers a subset of what that one covers to the right of `p`, so placing it there is never worse. Then skip to `p + 3` and repeat.

This gives the same count as charging each maximal dark gap `⌈length / 3⌉`. A new bulb can't help two gaps at once: every working bulb lights at least 2 cells (`v ≥ 1`, clamped at most on one side), so two gaps are at least 3 apart and a 3-cell bulb can't touch both. The scan just avoids finding the gaps explicitly.

## Approach

1. Build `diff` of size `n + 1`. For each `i` with `lights[i] = v > 0`, add 1 at `max(0, i - v)` and subtract 1 at `min(n - 1, i + v) + 1`.
2. Scan `i` from 0, keeping the running prefix sum `lit` (the number of working bulbs covering `i`).
3. If `lit > 0`, move on to `i + 1`. Otherwise install a bulb at `i + 1`, count it, and jump to `i + 3`, adding the `diff` entries passed over to the running sum along the way.
4. Return the count.

Example 2, `[0,0,0,2,0]`: the bulb at 3 lights 1 to 4, so only position 0 is dark. One bulb at position 1 covers it.

## Complexity

- **Time:** O(n)
- **Space:** O(n) for the difference array

## Edge Cases

- Everything dark (example 1, `[0,0,0,0]`): `⌈n / 3⌉` bulbs, here 2.
- Everything already lit (e.g. any `lights[i] = n`): 0.
- `n = 1, [0]`: 1. A bulb at position 1 doesn't exist, but the bulb at 0 covers it just the same, and the scan only counts bulbs, not where they sit.
- A jump that lands on lit cells, e.g. `[0,0,0,0,2,0,0]`: position 0 is dark, the new bulb lights 0 to 2, and the scan resumes at 3, which is already lit by the bulb at 4 (2 to 6 lit). Answer 1.
- Bulb ranges past either end: clamped to `0` and `n - 1` before marking.
- `lights[i]` up to `n`: a single bulb can light the whole road, and the difference array still costs O(1) to mark it.
