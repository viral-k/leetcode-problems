# Approach

**Tags:** `Math`, `Binary Search`, `Combinatorics`, `Number Theory`

## Intuition

Listing ugly numbers one at a time is hopeless when `n` is `10^9`. But counting how many are at most `x` is easy with inclusion-exclusion:

```
count(x) = x/a + x/b + x/c
         - x/lcm(a,b) - x/lcm(a,c) - x/lcm(b,c)
         + x/lcm(a,b,c)
```

The single terms count numbers divisible by `a`, `b` or `c`. A number divisible by two of them is counted twice, so the pairwise LCM terms take one copy away. A number divisible by all three is added 3 times and removed 3 times, so the last term adds it back once.

`count(x)` never decreases as `x` grows, so the `n`-th ugly number is the smallest `x` with `count(x) >= n`, found by binary search. That `x` is itself ugly, because `count` only goes up at ugly numbers.

## Approach

1. Compute `ab = lcm(a, b)`, `ac = lcm(a, c)`, `bc = lcm(b, c)` and `abc = lcm(ab, c)`, using `lcm(x, y) = x / gcd(x, y) * y`.
2. Binary search on `[1, 2 * 10^9]`. The problem guarantees the answer is in that range.
3. At `mid`: if `count(mid) >= n`, keep `mid` as a candidate and search left, otherwise search right.

## Complexity

- **Time:** O(log R + log(min(a, b, c))) with `R = 2 * 10^9`: about 31 steps, plus the GCDs
- **Space:** O(1)

## Edge Cases

- Overlapping divisors (example 2, `a = 2, c = 4`): every multiple of 4 is also a multiple of 2. The LCM terms remove the double count, so 4 and 8 are counted once.
- `a = 1`: every positive integer is ugly, and the answer is `n`
- Equal values (`a = b = c`): all LCMs equal `a`, and the count is `x/a`
- Large coprime values: `lcm(a, b, c)` can reach `10^18`, which fits in a `long`. Dividing before multiplying (`x / gcd * y`) keeps each intermediate below the final LCM.
- The search must find the smallest `x` with `count(x) >= n`, not any `x` with `count(x) == n`. Several non-ugly numbers after the answer have the same count.
