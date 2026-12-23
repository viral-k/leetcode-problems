# Approach

**Tags:** `Array`, `Math`, `Geometry`

## Intuition

The path always turns left, so it is a spiral. A spiral that never crosses itself either keeps growing outward, keeps shrinking inward, or grows for a while and then shrinks. Once it is shrinking, the new move is boxed in by the last few moves, and it can only hit something nearby.

That gives a local check. Move `i` can only touch move `i - 3`, `i - 4` or `i - 5`:

- Moves `i - 1` and `i - 2` share an endpoint with it and are perpendicular or opposite, so touching them is just the turn.
- Anything older than `i - 5` is walled off by moves `i - 3` to `i - 5`. To reach it, move `i` would have to cross one of those first, and that is caught earlier.

So for each `i` there are three patterns to check, each on six numbers or fewer.

## Approach

With `d = distance`, for each `i >= 3`:

1. **Hits move `i - 3`:** `d[i] >= d[i - 2]` and `d[i - 1] <= d[i - 3]`. Move `i - 1` is no longer than move `i - 3`, so move `i` comes back inside the spiral, and it is long enough to reach move `i - 3`. Example 1, `[2, 1, 1, 2]`, is this case.
2. **Lands on move `i - 4`:** `d[i - 1] == d[i - 3]` and `d[i] + d[i - 4] >= d[i - 2]`. Moves `i` and `i - 4` lie on the same line, and together they cover the length of move `i - 2`, so they meet. Example 3, `[1, 1, 1, 2, 1]`, is this case.
3. **Hits move `i - 5`:** all of
   - `d[i - 2] >= d[i - 4]`: move `i - 2` reaches past move `i - 4`
   - `d[i - 3] - d[i - 5] <= d[i - 1] <= d[i - 3]`: move `i - 1` ends between the lines of moves `i - 5` and `i - 3`
   - `d[i] >= d[i - 2] - d[i - 4]`: move `i` is long enough to reach move `i - 5`

   This happens when a growing spiral starts to shrink and cuts back across an older move.

Return `true` at the first match. Otherwise the path never crosses.

## Complexity

- **Time:** O(n)
- **Space:** O(1)

## Edge Cases

- Fewer than 4 moves: three moves can't cross, so `false`
- Touching counts as crossing: example 3 only meets at the origin, and the `>=` and `<=` comparisons include it
- A square, `[1, 1, 1, 1]`: the last move ends at the start, which is case 1 with equality
- Growing forever (example 2, or `1, 2, ..., 10^5`): case 1 needs `d[i - 1] <= d[i - 3]`, which never holds
- Shrinking forever: each move is shorter than two moves before, so it never reaches back
- Growing then shrinking safely: `[1, 1, 2, 2, 3, 3, 4, 4, 10, 4, 4, 3, 3, 2, 2, 1, 1]` turns inward without touching anything
- Sums stay under `2 · 10^5`, so `int` is fine in Java
