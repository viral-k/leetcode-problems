# Approach

**Tags:** `Array`, `Depth-First Search`, `Breadth-First Search`, `Matrix`

## Intuition

A flood fill (DFS or BFS) works, but it ignores the strongest guarantee in the statement: every group is a rectangle, and no two groups touch. A rectangle is fixed by two corners, so there's no need to visit its inside at all.

The top-left corner of a group is the only farmland cell in that group with forest (or the grid edge) both above it and to its left. Any other cell of the rectangle has a farmland neighbour above or to the left from the same group. And since groups never touch, a neighbour from a different group can't get in the way.

From the top-left corner, walking down the left column until the farmland stops gives the bottom row, and walking right along the top row gives the right column.

## Approach

1. Scan every cell `(r, c)`.
2. Skip it unless it is farmland, the cell above is forest or off the grid, and the cell to the left is forest or off the grid.
3. From that corner, step `r2` down while `land[r2 + 1][c]` is farmland, and step `c2` right while `land[r][c2 + 1]` is farmland.
4. Record `[r, c, r2, c2]`.

The grid is never modified, so no visited set is needed.

## Complexity

- **Time:** O(m · n). The scan touches each cell once, and each walk covers one edge of a rectangle, so all walks together touch at most `m · n` cells.
- **Space:** O(1) besides the output

## Edge Cases

- No farmland (example 3): no corner is found and the result is empty
- A single-cell group (example 1, `[0, 0, 0, 0]`): both walks stop at once
- The whole grid is one group (example 2): one corner at `(0, 0)`, both walks reach the far edges
- Groups touching the grid border: the bounds checks stop the walks, and a missing row above or column to the left counts as forest
- Diagonal neighbours: groups may touch at a corner (`[[1, 0], [0, 1]]`), which isn't 4-directional adjacency, and each still has its own top-left corner
- One row or one column: the walk in the other direction stops at once
