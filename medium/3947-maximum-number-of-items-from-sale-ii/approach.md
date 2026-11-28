# Approach

**Tags:** `Array`, `Greedy`, `Sorting`

## Intuition

Let `g_i` be the number of other items whose factor is a multiple of `factor_i`. Each purchased copy of `i` can claim one free copy, and each target `j` only once. So `k` copies of `i` bring in `min(k, g_i)` free copies, and the items don't interact at all.

That turns every purchase into one of two kinds:

- a **double**: one of the first `g_i` copies of item `i`. It costs `price_i` and is worth 2 copies.
- a **single**: any other copy. It is worth 1, so only the cheapest price `q = min(price)` is worth using.

With `t` doubles of total cost `S` and the rest spent on singles, the total is

`2t + (budget - S) // q = (budget + Σ (2q - p_u)) // q`, summed over the chosen doubles `u`.

Each double adds `2q - p_u` inside a monotone floor. So a double helps exactly when `p_u <= 2q`, and cheaper doubles help more. For a fixed `t`, the cheapest `t` doubles also leave the most budget. The best plan is therefore to take doubles in increasing price while `p <= 2q` and the budget lasts, then fill the rest with singles at `q`.

## Approach

1. Count how many items have each factor: `cnt[f]`. `g_i = (sum of cnt[m] over multiples m of factor_i) - 1`.
2. Sort the items with `g_i > 0` by price.
3. Walk them in order and stop once `p > 2q`. Take `k = min(g_i, left // p)` doubles, so `t += k` and `left -= k * p`. Stop once nothing more is affordable.
4. Answer = `2t + left // q`.

The `g_i` values can add up to about `10^10`, so the doubles are handled one item at a time as a block of `k`, never one by one.

## Complexity

- **Time:** O(n log n) for the sort, plus the harmonic sum over multiples
- **Space:** O(n)

## Edge Cases

- No item can give freebies (`g_i = 0` everywhere): answer `budget // q`
- A double costs exactly `2q`: it's a tie with two singles, and taking it is harmless
- The budget runs out partway through one item's doubles: take `left // p` of them
- Large answer: all prices 1 and all factors 1 give `2 * budget = 2·10^9`, which overflows a 32-bit int. Java uses `long` internally. LeetCode's stub returns `int`, so the result is cast at the end.
