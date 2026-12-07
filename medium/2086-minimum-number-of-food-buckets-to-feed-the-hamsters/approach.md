# Approach

**Tags:** `String`, `Dynamic Programming`, `Greedy`

## Intuition

Go through the hamsters from left to right. When a hamster is reached, every hamster to its left has already been fed. If a bucket already sits on its left, it's fed too. Otherwise it needs a new bucket, at `i - 1` or `i + 1`.

The right side is never worse. Both spots feed this hamster. A bucket at `i - 1` can only also feed a hamster at `i - 2`, which is already fed. A bucket at `i + 1` can also feed a hamster at `i + 2`, which hasn't been handled yet. So take `i + 1` when it's empty, fall back to `i - 1`, and if neither is empty the hamster can't be fed.

## Approach

1. Keep `last`, the position of the most recent bucket, starting at -2.
2. For each `'H'` at index `i`:
   - if `last == i - 1`, it's already fed
   - otherwise, if `i + 1` is in range and empty, put a bucket there
   - otherwise, if `i - 1` is in range and empty, put a bucket there
   - otherwise return -1
3. Return the number of buckets placed.

## Complexity

- **Time:** O(n)
- **Space:** O(1)

## Edge Cases

- `"H.H"`: one bucket in the middle feeds both, answer 1
- `"HH"`, `"H"`, or three hamsters in a row (example 3): some hamster has no empty neighbour, answer -1
- `"HH."` / `".HH"`: the hamster next to the gap takes the bucket, but the other one has nothing, answer -1
- `"H..H"` (example 1): the gap is two cells wide, so the two hamsters can't share and the answer is 2
- No hamsters: the answer is 0
- The fallback to the left matters when the right cell holds a hamster: in `".HH."` the first hamster gets a bucket at 0 and the second at 3, answer 2
