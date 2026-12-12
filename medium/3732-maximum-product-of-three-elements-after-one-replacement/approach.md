# Approach

**Tags:** `Array`, `Math`, `Greedy`, `Sorting`

## Intuition

Every value, original or replaced, has absolute value at most 10^5. So any product of three elements is at most `|a| * |b| * 10^5`, where `|a|` and `|b|` are the two largest absolute values in `nums`.

That bound is always reachable. Keep the elements with those two absolute values, and replace some third element (there is one, since `n >= 3`) with `10^5` or `-10^5`. Picking the sign to match the sign of `a * b` makes the product positive, or 0 if one of them is 0.

So the answer is just `|a| * |b| * 10^5`. The signs of the original values never matter.

## Approach

1. One pass over `nums`, tracking the two largest absolute values `first >= second`.
2. Return `first * second * 100000`.

## Complexity

- **Time:** O(n)
- **Space:** O(1)

## Edge Cases

- Fewer than two non-zero values (example 3, `[0, 10, 0]`): `second = 0`, so the answer is 0, and no replacement can avoid a 0 among the other two factors
- All negative (example 2): the two largest absolute values are `-4` and `-3`, their product is positive, so the replacement is `+10^5`
- Mixed signs (example 1): `7 * -5` is negative, so the replacement is `-10^5`
- `n = 3`: the element outside the chosen pair is the one replaced, even if it holds a large value itself (`[100000, 100000, 100000]` still gives `10^15`)
- Largest answer: `10^5 * 10^5 * 10^5 = 10^15`, past `int`, so Java uses `long`
- Duplicates of the maximum: `[5, 5, 1]` takes both 5s, giving `25 * 10^5`
