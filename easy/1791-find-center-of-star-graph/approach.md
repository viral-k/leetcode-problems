# Approach

**Tags:** `Graph`

## Intuition

The center of a star is on **every** edge, and no other node is on more than one. So any two edges share exactly one node, the center. Looking at the first two edges is enough, and the rest of the input doesn't need to be read.

## Approach

Take `edges[0] = [a, b]`. If `a` appears in `edges[1]`, it's the center. Otherwise `b` is.

## Complexity

- **Time:** O(1)
- **Space:** O(1)

## Edge Cases

- Center listed second in an edge (example 1, `[4,2]`): the membership check doesn't depend on order
- Smallest star (`n = 3`, two edges): still exactly two edges to compare
- The input is guaranteed to be a valid star, so there is no need to validate the other edges
