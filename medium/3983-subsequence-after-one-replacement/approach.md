# Approach

**Tags:** `Two Pointers`, `String`

## Intuition

Replacing `s[i]` with any letter turns that position into a wildcard that matches any single character of `t`. A wildcard matches everything the original letter matched, so "at most one replacement" is the same as "exactly one wildcard somewhere".

With the wildcard at `i`, `s` fits in `t` when three things hold: `s[:i]` fits in a prefix of `t`, `s[i+1:]` fits in a suffix of `t`, and at least one character of `t` lies between them for the wildcard. To leave the most room in the middle, the prefix should end as early as possible and the suffix should start as late as possible. Greedy matching gives both: matching left to right uses the shortest prefix, and matching right to left uses the shortest suffix.

## Approach

1. Right-to-left greedy pass: `suf[j]` is the latest start in `t` such that `t[suf[j]:]` contains `s[j:]` as a subsequence. `suf[n] = m`. If some `s[j:]` doesn't fit at all, every `suf` from there down stays at `-1`.
2. Left-to-right greedy pass with `used` = the number of characters of `t` taken by `s[:i]` (starting at 0). Before matching `s[i]`, check the wildcard at `i`: if `used < suf[i + 1]`, a free character exists at index `used`, so return `true`.
3. Then match `s[i]` normally: find it in `t` at or after `used`. If it isn't there, no later prefix can fit either, so return `false`.
4. If the loop ends without returning, return `false`. In practice the check at `i = n - 1` already succeeds whenever `s[:n-1]` fits with a character to spare.

## Complexity

- **Time:** O(n + m). Each pass moves a pointer through `t` once.
- **Space:** O(n) for `suf`

## Edge Cases

- `s` already a subsequence of `t`: the wildcard still works anywhere, since it matches whatever the original letter matched
- `len(s) > len(t)`: no split leaves room, so the answer is `false`
- `len(s) == len(t)`: the strings can differ in at most one position
- Wildcard at the first or last position: `suf[n] = m` and `used = 0` at `i = 0` cover the two ends
- Example 2 (`plane` in `apple`): `s[1:]` needs `l, a, n, e` in order, but `t` has no `n`, and every other split also fails
- Single characters: `s = "a", t = "b"` is `true`, since the one character can become `b`
