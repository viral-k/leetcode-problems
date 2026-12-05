# Approach

**Tags:** `String`, `Stack`, `Simulation`

## Intuition

This is bracket matching. Scan left to right and keep the characters that survive so far on a stack. The stack never holds an adjacent consecutive pair, because any such pair would already have been removed. So the only new pair a character can form is with the stack's top.

The stack also gives the right order. The rule removes the *leftmost* pair first. When the scan reaches `c`, everything before it is already reduced and has no pair, so `(top, c)` is the leftmost pair available. Removing it can expose a new top, but that new top gets compared with the *next* incoming character, which again is the leftmost possibility.

## Approach

1. Keep a stack of characters.
2. For each `c` in `s`: if the stack is non-empty and `(c - top) mod 26` is `1` or `25`, pop. Otherwise push `c`.
3. Return the stack joined into a string.

The `mod 26` check covers the circular `'a'`/`'z'` case, and checking both `1` and `25` covers either order.

## Complexity

- **Time:** O(n)
- **Space:** O(n)

## Edge Cases

- Everything cancels (example 2): returns `""`
- Wrap-around pair `"za"` or `"az"` (example 3): removed
- Equal neighbours (`"aa"`): not consecutive, so both stay
- Cascades (`"abba"` → after `"ab"` goes, `"ba"` goes): the stack handles them because a pop exposes the earlier character to the next one
- One character: returned as is
