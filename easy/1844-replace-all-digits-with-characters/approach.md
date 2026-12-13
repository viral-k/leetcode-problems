# Approach

**Tags:** `String`

## Intuition

Letters sit at even indices and digits at odd ones, so each digit's partner is the letter just before it. `shift(c, x)` is character arithmetic: add `x` to the character code of `c`. The problem guarantees the result never passes `'z'`, so there's no wraparound.

## Approach

1. Copy `s` into a mutable character array.
2. For each odd index `i`, set `chars[i] = chars[i - 1] + digit(chars[i])`.
3. Join the array back into a string.

Each step reads `chars[i - 1]`, an even index, which the loop never writes. So it always sees the original letter, never a replaced digit.

## Complexity

- **Time:** O(n)
- **Space:** O(n) for the character array (strings are immutable in both languages)

## Edge Cases

- Length 1 (`"a"`): no odd index, so the string comes back unchanged
- Odd length (example 2): the last character is a letter with no digit after it and stays as it is
- Digit `0`: `shift(c, 0) = c`, so the letter is repeated (`"x0"` gives `"xx"`)
- Largest shift: `"q9"` gives `"qz"`. The guarantee rules out anything past `'z'`.
