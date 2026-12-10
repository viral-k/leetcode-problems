# Approach

**Tags:** `Array`, `Hash Table`, `Simulation`

## Intuition

Each operation names a value, not an index, so the slow part is finding where that value sits. Scanning for it costs O(n) per operation. Since the values stay distinct the whole time, a map from value to index finds it in O(1). When a value is replaced, its index moves to the new value's entry.

## Approach

1. Build `where[value] = index` for every element of `nums`.
2. For each operation `[old, new]`:
   - `i = where[old]`
   - `nums[i] = new`, then `where[new] = i`
3. Return `nums`.

The stale `where[old]` entry can stay. Lookups only use values currently in `nums`, and if `old` comes back later, the operation that brings it back overwrites the entry.

Python uses a dict. Java uses an `int[]` of size `10^6 + 1`, since values are at most `10^6`, which avoids boxing on 10^5 operations.

## Complexity

- **Time:** O(n + m)
- **Space:** O(n) for the dict in Python, O(V) with V = 10^6 for the array in Java

## Edge Cases

- A value removed and later added back (example 2: 1 becomes 3, then 2 becomes 1): the new operation overwrites the stale entry, so it points at the right index
- Chains on one slot: `[[1, 3], [3, 5], [5, 7]]` moves the same index along each time
- `n = 1`: every operation hits index 0
- Operations that don't touch a slot leave it unchanged
