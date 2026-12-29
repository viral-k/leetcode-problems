# Approach

**Tags:** `Array`, `Dynamic Programming`, `Bit Manipulation`, `Graph`, `Topological Sort`

## Intuition

Without edges the answer is easy: put higher scores later, i.e. sort ascending. Edges break that, and there's no greedy fix. Ordering jobs under precedence constraints to maximize a weighted sum of positions is the classic `1 | prec | Σ wⱼCⱼ` scheduling problem, which is NP-hard. The small `n ≤ 22` is the hint to go exponential, over subsets.

What matters about the nodes already placed is only which set they form, not their order. If the first `k` positions hold exactly the nodes in `mask`, the next node gets position `k + 1` whatever order they came in. So:

- `dp[mask]` = the best profit when the nodes of `mask` fill positions `1..|mask|`.
- The last of them, node `v`, sits at position `|mask|`. It's allowed there if all its predecessors are in `mask`, and `mask \ {v}` must itself be a valid prefix.
- `dp[mask] = max over such v of dp[mask \ {v}] + score[v] · |mask|`.

The answer is `dp[all nodes]`. Every mask that isn't closed under predecessors stays impossible.

## Approach

1. Build `pre[v]`, a bitmask of the direct predecessors of `v`.
2. **Java:** go through masks in increasing order. Every subset of `mask` is a smaller number, so `dp[mask]` is final when reached. Skip impossible masks. For each `v` outside `mask` with `pre[v] ⊆ mask`, push `dp[mask] + score[v] · (|mask| + 1)` into `dp[mask | v]`.
3. **Python:** the same recurrence, about 92 million steps at `n = 22`, is far too slow as a Python loop, so it uses numpy one popcount layer at a time. All masks of size `k` depend only on masks of size `k - 1`, so a whole layer can be computed at once: for each `v`, gather `dp[mask ^ (1 << v)]` for the layer, add `score[v] · k`, mask out the rows where `v` or its predecessors are missing, and keep the elementwise maximum.
4. Impossible masks hold a large negative sentinel. Profits top out near `2.53 · 10^7` (`10^5 · (1 + ... + 22)`), so `int` / `int32` is enough, and the sentinel `-2^30` stays negative after adding at most 22 scores.

## Complexity

- **Time:** O(2^n · n)
- **Space:** O(2^n)

At `n = 22` that is about 92 million transitions and a 16 MB `dp` array.

## Edge Cases

- No edges: every subset is valid (the slowest case), and the answer equals sorting the scores ascending.
- A chain `0 → 1 → ... → n-1`: only one order is valid, so the answer is `Σ score[i] · (i + 1)`. Only `n + 1` masks are reachable.
- `n = 1`: the answer is `score[0]`.
- Example 2: node 0 must come first, then the larger score (6, node 1) goes last, giving `1·1 + 3·2 + 6·3 = 25`.
- Transitive edges such as `0 → 1`, `1 → 2` and `0 → 2` are harmless: `pre` just records both.
- A node with a high score but many dependants: it can't simply be pushed to the end. This is why a greedy by score fails, and the DP handles it.
