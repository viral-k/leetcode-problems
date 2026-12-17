# Approach

**Tags:** `Array`, `Enumeration`

## Intuition

Look at the differences `d[k] = nums[k + 1] - nums[k]` instead of the values. A subarray of `k` elements is arithmetic exactly when it covers `k - 1` equal differences in a row. So group the differences into runs of equal value, each with a value and a length.

Changing `nums[i]` touches only the two differences around it, `d[i - 1]` and `d[i]`, and it keeps their sum fixed. That leaves two useful moves:

- **Extend a run.** Change the element just past the end of the longest run (or just before its start) so the next difference matches. That adds one element: `longest + 2` elements in total, capped at `n`.
- **Join across a boundary.** Take the last difference `a` of run `j` and the first difference `b` of run `j + 1`. Changing the element between them can turn both into their average `D = (a + b) / 2`, if that is an integer. Since `a != b`, neither `a` nor `b` equals `D`. So run `j` can only carry on past `a` if it is a single difference, in which case the run before it joins when its value is `D`. The same goes for the right side with runs `j + 1` and `j + 2`.

Changing an element inside a run, or at a boundary where no neighbouring run matches `D`, gives at most 3 elements, and extending already gives at least 3 (since `n >= 4`). So these two moves cover every case.

## Approach

1. Compute `d`, then compress it into runs `(vals[j], lens[j])`.
2. `best = min(n, max(lens) + 2)`.
3. For each boundary `j` between run `j` and run `j + 1`:
   - skip it if `vals[j] + vals[j + 1]` is odd
   - `D = (vals[j] + vals[j + 1]) / 2`, `total = 3` (the two changed differences)
   - if `lens[j] == 1` and `vals[j - 1] == D`, add `lens[j - 1]`
   - if `lens[j + 1] == 1` and `vals[j + 2] == D`, add `lens[j + 2]`
   - update `best`
4. Return `best`.

In Python the differences, run starts, lengths and values come from `map`, `compress` and slicing, so only the boundary loop runs in the interpreter. Arrays with long runs have few boundaries and finish almost at once.

## Complexity

- **Time:** O(n). One pass builds the runs, and there are at most `n - 2` boundaries.
- **Space:** O(n) for the differences and runs

## Edge Cases

- Example 1: differences `-2, -2, 5, -9` form runs `(-2, 2), (5, 1), (-9, 1)`. At the boundary between 5 and -9 the average is -2. The run `(5, 1)` is a single difference and the run before it has value -2, so it joins: `3 + 2 = 5`.
- Example 2: the statement's explanation (`[-2, 2, 6, 7]`) isn't actually arithmetic, but the answer 3 is right, for example by changing 7 to 10 to get `[2, 6, 10]`
- Odd average: `[1, 2, 4, 5]` has differences `1, 2, 1`. Both boundaries have odd sums, so the answer comes from extending: 3
- Joining both sides: `[1, 3, 4, 7, 9]` has differences `2, 1, 3, 2`. At the boundary between 1 and 3 the average is 2, and both neighbouring runs are 2, giving `3 + 1 + 1 = 5`
- Already arithmetic: one run of `n - 1` differences, and `min(n, n + 1) = n`
- Alternating (`[1, 3, 1, 3, ...]`): differences `2, -2, 2, ...` average to 0 at every boundary, which matches nothing, so the answer is 3
- Negative sums: `s & 1` and `s >> 1` are exact for even negative `s` in both languages
- Values are at most 10^5, so differences and their sums fit easily in `int`
