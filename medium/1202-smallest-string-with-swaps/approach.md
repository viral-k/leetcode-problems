# Approach

**Tags:** `Array`, `Hash Table`, `String`, `Union Find`, `Sorting`

## Intuition

Swaps can be repeated as often as you like, so any two indices in the same connected component of the `pairs` graph can effectively trade characters. In fact any arrangement of a component's characters over its positions can be reached. Each component is therefore independent: put its letters in sorted order across its positions, smallest letter at the smallest index.

The usual solution sorts each component's characters, which is O(n log n). The alphabet has only 26 letters, so counting them per component and handing them out in order is linear.

## Approach

1. Union-find over the indices, merging each pair.
2. `count[root][c]`: how many times letter `c` occurs in each component.
3. Walk the indices left to right. For index `i` with root `r`, move `ptr[r]` past letters that are used up and write that letter. Then decrement its count.

Indices are visited in increasing order, so within each component the smallest letters go to the smallest positions. That is the lexicographically smallest result.

## Complexity

- **Time:** O((n + m) α(n) + 26 · n), where `m = len(pairs)`. That is linear: each component's pointer moves at most 26 steps.
- **Space:** O(26 · n) in the worst case for the per-component counts. Only roots get a row in Python, and Java allocates `26 · n` ints.

## Edge Cases

- No pairs: every index is its own component, and the string is unchanged
- A pair `[i, i]` or repeated pairs: union is a no-op
- One component covering everything: the answer is `s` sorted
- Chains (example 3): swaps compose, so the whole chain is one component
