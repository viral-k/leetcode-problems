# Approach

**Tags:** `Array`, `Hash Table`, `Design`

## Intuition

This is bookkeeping. Each bill needs a price lookup for every product on it, and something has to know which customer is the `n`-th.

Product IDs are at most 200, so a plain array indexed by ID works as the lookup table, with no hashing. For the discount, a counter that wraps back to 0 at `n` marks every `n`-th customer.

## Approach

1. Constructor: store `n` and `discount`, and fill `price[products[i]] = prices[i]` in an array of size 201.
2. `getBill(product, amount)`:
   - add up `amount[j] * price[product[j]]` as an integer
   - increase the counter; if it reaches `n`, reset it to 0 and return `bill * (100 - discount) / 100`
   - otherwise return `bill`

## Complexity

- **Time:** O(m) for the constructor with `m` products, O(k) per `getBill` with `k` items on the bill
- **Space:** O(1) beyond the input, since the price table has a fixed size of 201

## Edge Cases

- `n = 1`: every customer gets the discount
- `discount = 0`: the "discounted" bill equals the subtotal. `discount = 100` makes it 0.
- The subtotal is added up exactly as an integer, and the only division is the final one. The largest bill is `200 * 1000 * 1000 = 2 * 10^8`, which fits in an `int`. Java uses `long` anyway, so the sum can't overflow if the limits change.
- Resetting the counter to 0 at `n`, instead of testing `count % n` on an ever-growing count, keeps the counter small. Either way gives the same answers within the 1000-call limit.
