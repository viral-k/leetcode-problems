# Approach

**Tags:** `Math`

## Intuition

Simulating all `n` rounds is O(n log n) toggles at best, and `n` goes up to 10^9. Look at one bulb at a time instead.

Bulb `k` (1-indexed) is toggled in round `i` exactly when `i` divides `k`. So it ends up toggled once per divisor of `k`, and it's on at the end exactly when `k` has an odd number of divisors.

Divisors come in pairs `d` and `k / d`. The only divisor without a different partner is `√k`, and that exists only when `k` is a perfect square. So the bulbs left on are the perfect squares 1, 4, 9, ... up to `n`, and there are `⌊√n⌋` of them.

## Approach

1. Return the integer square root of `n`.
2. Python's `math.isqrt` is exact for any size. In Java, `(int) Math.sqrt(n)` is safe here: for `n ≤ 10^9`, a perfect square's root is exact in a double, and the root of `(k+1)^2 - 1` sits about `1 / (2(k+1))` below `k + 1`, far more than the rounding error, so the cast never rounds up to the wrong integer.

Example 1, `n = 3`: bulb 1 has one divisor (on), bulb 2 has two (off), bulb 3 has two (off). Only 1 is a square, and `⌊√3⌋ = 1`.

## Complexity

- **Time:** O(1)
- **Space:** O(1)

## Edge Cases

- `n = 0`: no bulbs, answer 0.
- `n = 1`: bulb 1 is turned on in round 1 and never touched again, answer 1.
- `n` a perfect square (e.g. 16): its last bulb is itself a square and stays on, answer `√n` exactly (4).
- `n` one below a perfect square (e.g. 15): answer 3, not 4. This is the case where a floating-point square root could round up, which the cast handles at these sizes.
- `n = 10^9`: answer 31622, since `31622^2 = 999,950,884` and `31623^2 = 1,000,014,129`.
