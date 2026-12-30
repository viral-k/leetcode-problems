# Approach

**Tags:** `Array`, `Hash Table`, `String`, `Counting`

## Intuition

Whether a string is distinct depends on the whole array, since a later copy can rule out an earlier one, so one pass can't decide it on the fly. Count first, then walk the array in order and pick out the strings with a count of 1. The `k`th of those is the answer.

## Approach

1. Count how many times each string appears.
2. Walk `arr` from the start. At each string with count 1, decrease `k`. When `k` hits 0, return that string.
3. If the walk ends first, there are fewer than `k` distinct strings, so return `""`.

Example 1, `["d","b","c","b","c","a"], k = 2`: `b` and `c` appear twice, so the distinct strings in order are `d`, `a`, and the 2nd is `"a"`.

## Complexity

- **Time:** O(n · L), with L ≤ 5 the string length, for hashing
- **Space:** O(n · L) for the counts

## Edge Cases

- Fewer than `k` distinct strings (example 3): return `""`.
- Every string distinct (example 2): the answer is `arr[k - 1]`.
- No distinct strings at all, e.g. `["a","a"], k = 1`: `""`.
- A string that appears 3 or more times is still not distinct, e.g. `["x","x","x","y"], k = 1` gives `"y"`.
- Strings that are prefixes of each other (`"aaa"`, `"aa"`, `"a"`) are different strings. Only exact matches count as copies.
