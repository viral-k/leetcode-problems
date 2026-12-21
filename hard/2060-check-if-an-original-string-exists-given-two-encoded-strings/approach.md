# Approach

**Tags:** `String`, `Dynamic Programming`

## Intuition

Read both encoded strings from left to right and decode them side by side. A letter decodes to itself. A number `v` decodes to `v` unknown letters, which can be anything.

At any moment one string may have decoded further than the other. The extra characters always come from a number, because a letter is only read when the other string has something to match it with. So the extra part is all unknown letters, and only its length matters, not its content. That gives a small state:

`(i, j, g)`: the first `i` characters of `s1` and the first `j` of `s2` have been read, and `s1` is `g` characters ahead (`g < 0` means `s2` is ahead).

The original string exists exactly when `(m, n, 0)` can be reached from `(0, 0, 0)`.

## Approach

From each reachable state, only the string that is behind moves:

- **`g > 0`, `s2` reads next.** A letter matches one of the unknown letters, so `g` drops by 1. A number `v` drops `g` by `v`, possibly below 0.
- **`g < 0`, `s1` reads next.** The same with the signs swapped.
- **`g = 0`.** If `s1` has a digit next, read a number from it. Otherwise, if `s2` has a digit next, read a number from that. Otherwise both have letters, which must be equal, and both move by one.

A run of digits can be split in several ways: `"123"` can be `123`, `12, 3`, `1, 23` or `1, 2, 3`. So "read a number" tries every number that starts at that digit, 1 to 3 digits long. The rest of the run is read in later steps, which covers every split.

Every move increases `i` or `j`, so going through them in increasing order visits each state after everything that leads to it.

Python stores all the gaps for one `(i, j)` in a single integer, with bit `1000 + g` set when the gap `g` is reachable. Reading a number `v` is then one shift by `v` for the whole set. Java uses a boolean array over `(i, j, g)`.

## Complexity

With `D = 2000` possible gaps and `w` the word size:

- **Time:** O(m · n · D / w) in Python and O(m · n · D) in Java. Each state has at most 3 moves.
- **Space:** O(m · n · D / w) in Python and O(m · n · D) in Java

## Edge Cases

- The gap stays within -999 to 999: only the string that is behind reads a number, and a number is at most 999
- Same digits, different splits: `"11"` and `"2"` match by reading `1, 1`, while `"1"` and `"2"` don't match
- A number against letters (example 1): `18` puts `s2` 18 ahead, and each letter of `s1` closes the gap by 1
- Letters under a number still have to line up afterwards: `"112s"` and `"g841"` match through 1 + 12 + `s` against `g` + 8 + 4 + 1
- One string ends while the other is ahead: no move is left, so `(m, n, 0)` isn't reached that way
- `"ab"` and `"a2"`: lengths 2 and 3, so `false`
- Digits are 1 to 9, so no number is 0 or starts with 0
