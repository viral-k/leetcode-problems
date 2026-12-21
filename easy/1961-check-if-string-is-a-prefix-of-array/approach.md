# Approach

**Tags:** `Array`, `Two Pointers`, `String`

## Intuition

The words have to be used in order, starting from the first, and each one in full. So there's nothing to choose: walk through `s` and check that each word sits exactly where the previous one ended. The answer is `true` only if some word ends exactly at the end of `s`.

## Approach

1. Keep `i`, the number of characters of `s` matched so far.
2. For each word:
   - If `s` doesn't have `word` at position `i`, return `false`.
   - Move `i` forward by the word's length. If `i` now equals `len(s)`, return `true`.
3. If the words run out first, return `false`.

`startswith(word, i)` compares in place, so no concatenated string is built.

## Complexity

- **Time:** O(|s|). Every word that matches uses up part of `s`, and the first one that doesn't ends the loop.
- **Space:** O(1)

## Edge Cases

- `s` ends in the middle of a word (`s = "ab"`, `words = ["a", "bc"]`): `"bc"` doesn't fit in the one character left, so `startswith` fails and the answer is `false`
- `s` is longer than all the words together: the loop ends without reaching the end of `s`, so `false`
- Only the first word is needed (`s = "i"`): returns `true` after one word, and later words don't matter
- `s` starts with a word from the middle of the list (example 2): the first word has to match, so `false`
