# Approach

**Tags:** `Hash Table`, `String`, `Dynamic Programming`

## Intuition

Summing the appeal substring by substring is O(n²) substrings, too many for 10^5. Turn the sum around instead: ask how many substrings each character adds 1 to.

A letter that appears several times in a substring should only be counted once. So count it at its first occurrence inside the substring. Position `i` is the first occurrence of `s[i]` in exactly the substrings that:

- start after the previous occurrence of the same letter (call it `prev`, or -1 if there is none), so the start is one of `prev + 1, ..., i`: that is `i - prev` choices
- end at `i` or later: `n - i` choices

So position `i` adds `(i - prev) · (n - i)` to the total. Every distinct letter of every substring has exactly one first occurrence, so the sum over all positions is the total appeal.

## Approach

1. Keep `last[c]`, the index of the most recent `c`, starting at -1.
2. For each `i`, add `(i - last[s[i]]) · (n - i)`, then set `last[s[i]] = i`.
3. Return the total.

## Complexity

- **Time:** O(n)
- **Space:** O(σ) for `last`, σ = 26

## Edge Cases

- One letter repeated (`"aaaa"`): every substring has appeal 1, so the total is the number of substrings, `n(n + 1) / 2`. Each step adds `1 · (n - i)`.
- All letters different (example 2): `prev = -1` everywhere, and each position adds `(i + 1)(n - i)`, the number of substrings that contain it
- Example 1, `"abbca"`: the second `b` only counts for substrings starting at index 2, adding `1 · 3`, and the second `a` for starts 1 to 4, adding `4 · 1`
- Overflow: the alphabet repeated over 10^5 characters gives about 1.3 · 10^11, past `int`, so Java uses `long` and casts before multiplying
