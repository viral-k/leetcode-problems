# Approach

**Tags:** `Array`, `Dynamic Programming`, `Prefix Sum`

## Intuition

Write `P` and `C` for the prefix sums of `nums` and `cost`. Subarray `i` covering `l..r` costs `(P[r + 1] + k · i) · (C[r + 1] - C[l])`. The `P` part depends only on where the subarray ends, but the `k · i` part depends on how many subarrays came before, which a plain DP over positions doesn't know.

The trick is to count the `k · i` part differently. Subarray `i` pays `k · cost(subarray i)` exactly `i` times. Hand those payments out instead: subarray 1 pays for itself, subarray 2 pays for itself, subarray 1 pays again for subarray 2, and so on. Then each subarray pays `k` times the cost of itself and everything after it. For the subarray that starts after prefix `j`, that is `k · (C[n] - C[j])`, which depends only on `j`.

Now the DP is over positions alone:

`dp[r] = min over j < r of dp[j] + P[r] · (C[r] - C[j]) + k · (C[n] - C[j])`

That is O(n²), which already passes for n = 1000. Rearranged, it becomes a line query:

`dp[r] = P[r] · C[r] + k · C[n] + min over j < r of (-C[j] · P[r] + dp[j] - k · C[j])`

Each earlier `j` is a line with slope `-C[j]` and intercept `dp[j] - k · C[j]`, evaluated at `x = P[r]`. All values are at least 1, so the slopes strictly decrease as `j` grows and the query points strictly increase. That is the setting for the monotone convex hull trick, which brings the total to O(n).

## Approach

1. Build `P` and `C`, set `dp = 0` for the empty prefix.
2. For `r = 1..n`:
   - Add the line for `j = r - 1` to the back of the hull. First pop the back line while it is never the minimum: with lines `l1, l2, l3` in slope order, `l2` is useless if `l3` overtakes `l1` no later than `l2` does, i.e. `(b3 - b1)(m1 - m2) <= (b2 - b1)(m1 - m3)`.
   - Query `x = P[r]`. Since queries only increase, pop the front line while the next one is at least as good at `x`. The front line is then the minimum.
   - `dp = P[r] · C[r] + k · C[n] + front(x)`.
3. Return the last `dp`.

Python uses a `deque`. Java uses two arrays with head and tail indices.

## Complexity

- **Time:** O(n). Each line is added once and removed at most once.
- **Space:** O(n) for the prefix sums and the hull

## Edge Cases

- One element: one subarray, `(nums[0] + k) · cost[0]`
- Example 1 in the rewritten form: the prefix part is `4 · 10 + 8 · 6 = 88`, and the `k` part is `1 · 16 + 1 · 6 = 22` (the first subarray pays for all 16 of cost, the second for its 6). That gives 110, the same as the statement's `50 + 60`.
- Large `k`: fewer, larger subarrays win, since every split adds another `k` times the remaining cost
- Overflow in Java: the answer stays under about `2 · 10^12`, and in the hull test the intercept gaps (about that size) multiply slope gaps (under `10^6`), giving under `2 · 10^18`, which fits in `long`
- Ties between lines (`<=` in both pops) only drop lines that are never strictly better, so the minimum is unchanged
