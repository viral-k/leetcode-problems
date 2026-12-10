# Approach

**Tags:** `Array`, `Hash Table`, `String`, `String Matching`, `Bit Manipulation`

## Intuition

Each mapping only ever applies to a character of `sub`, and each position is replaced at most once. So position `j` of `sub` matches a character `c` of `s` exactly when `c == sub[j]` or `sub[j] -> c` is a mapping. The replacements at different positions don't interact, which makes this plain pattern matching where each pattern position accepts a set of characters.

Checking every window costs O(n·m), up to 25 million character checks. The Shift-And algorithm runs the same match with bitsets instead: bit `j` of a running state means "the last `j + 1` characters of `s` match `sub[0..j]`". Advancing by one character of `s` is a shift, an OR and an AND over the whole state, so all `m` prefixes are updated in O(m / 64) word operations.

## Approach

1. For every character `x`, build `pos[x]`: the bitmask of positions `j` where `sub[j] == x`.
2. For every character `c`, build `accept[c]`: the positions that can turn into `c`. Start with `pos[c]`, then for each mapping `old -> new` OR `pos[old]` into `accept[new]`.
3. Scan `s` with a state `D = 0`. For each character `c`:
   - `D = ((D << 1) | 1) & accept[c]`. The shift extends every partial match by one, the `| 1` starts a new match at this character, and the AND keeps only the extensions that `c` can satisfy.
   - If bit `m - 1` is set, a full window matched, so return `true`.
4. Return `false` after the scan.

Python's big integers serve as the bitset directly. Java uses a `long[]` of `ceil(m / 64)` words and carries the top bit of each word into the next one during the shift.

## Complexity

- **Time:** O(n·m / w + m + k), with `w = 64` the word size and `k` the number of mappings. Building `accept` is O(k) bitset ORs, each O(m / w).
- **Space:** O(σ·m / w) for the masks, with σ = 62 possible characters

## Edge Cases

- Mappings are one-way: in example 2, `o -> 0` lets an `o` in `sub` become `0`, never the reverse
- A character can map to several targets (`t -> 7` and `t -> 8`), and each occurrence in `sub` picks its own target independently
- A mapping whose `old` never appears in `sub` adds nothing, since `pos[old]` is 0
- Duplicate mappings are harmless: OR-ing the same mask twice changes nothing
- `sub` as long as `s`: only one window, and the bit `m - 1` check fires only on the last character
- Case matters: `F` and `f` are different characters, and only an explicit mapping connects them
- Java: bits above `m - 1` in the top word are never set in any `accept` mask, so the AND clears whatever the shift pushes there
