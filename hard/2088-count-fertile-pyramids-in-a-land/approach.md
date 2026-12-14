# Approach

**Tags:** `Array`, `Dynamic Programming`, `Matrix`

## Intuition

A pyramid of height `h` with its apex at `(r, c)` contains the pyramids of height `h - 1` with their apexes at the three cells under it, `(r + 1, c - 1)`, `(r + 1, c)` and `(r + 1, c + 1)`, plus the apex itself. Their union covers the whole shape, and nothing else is needed.

So if `H[r][c]` is the tallest pyramid with its apex at `(r, c)` (a lone fertile cell counts as height 1), then for a fertile cell:

`H[r][c] = 1 + min(H[r+1][c-1], H[r+1][c], H[r+1][c+1])`

with barren or out-of-grid cells counting as 0. Any height from 2 to `H[r][c]` also works at that apex, which gives `H[r][c] - 1` plots there.

An inverse pyramid is a pyramid on the grid flipped upside down, so the same count runs again with the rows in the other order.

## Approach

1. `count(rows)`: walk the rows in the given order, keeping only the previous row's heights (`below`), padded with a 0 on each side.
   - For a fertile cell, `h = 1 + min` of the three heights under it, and add `h - 1` to the total.
   - A barren cell has height 0.
2. Pyramids: `count` from the bottom row to the top.
3. Inverse pyramids: `count` from the top row to the bottom.
4. Return the sum.

## Complexity

- **Time:** O(m · n), two passes with O(1) work per cell
- **Space:** O(n) for two rows of heights

## Edge Cases

- One row: nothing sits below or above, every `h` is at most 1, so the answer is 0
- One column: each apex has out-of-grid neighbours on both sides, so `h` is at most 1, and the answer is 0
- An all-fertile 2 x 3 grid (example 2): one pyramid at the top middle and one inverse pyramid at the bottom middle
- Height 1 is a single cell and isn't a plot, which is why each apex adds `h - 1`, not `h`
- An all-fertile 3 x 3 grid gives 4: pyramids of height 2 at `(0, 1)` and `(1, 1)` (height 3 would need 5 columns), and two inverse ones at `(2, 1)` and `(1, 1)`
- Largest count: among all-fertile grids with `m · n <= 10^5`, the biggest total is 14,785,792 (223 x 448), well inside `int`
