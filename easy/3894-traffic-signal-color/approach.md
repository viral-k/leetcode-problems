# Approach

**Tags:** `Math`, `String`, `Simulation`

## Intuition

The rules are three disjoint conditions on one number, so the answer is a direct lookup: check each rule and fall back to `"Invalid"`.

## Approach

1. If `timer == 0`, return `"Green"`.
2. If `timer == 30`, return `"Orange"`.
3. If `30 < timer <= 90`, return `"Red"`.
4. Otherwise return `"Invalid"`.

## Complexity

- **Time:** O(1)
- **Space:** O(1)

## Edge Cases

- `timer = 0`: `"Green"`.
- `timer = 30`: `"Orange"`, not `"Red"`, because the red range starts strictly above 30.
- `timer = 31` and `timer = 90`: both ends of the red range, `"Red"`.
- `timer = 91` up to 1000: `"Invalid"`.
- `1 <= timer <= 29` (example 2 uses 5): `"Invalid"`. None of the rules cover this gap.
