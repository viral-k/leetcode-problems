# Approach

**Tags:** `Union Find`, `Graph`, `Hash Set`

## Intuition

Friendship groups are connected components, so a request `(u, v)` merges their components. It's allowed unless the merged group would contain both ends of some restriction. Equivalently, it fails exactly when the two components are directly "banned" from each other, meaning some restriction has one person in each.

The common solution checks every restriction on every request, which costs O(R · Q). Instead, keep the bans at the component level. Each root stores the set of roots it is banned from. A request is one set lookup. A merge relabels the smaller ban set into the larger one, and with that small-to-large rule each ban entry is moved only O(log R) times.

## Approach

1. Union-find over people. `banned[r]` is the set of roots that root `r` can't join, and it's kept symmetric. Each restriction `[x, y]` starts as `y` in `banned[x]` and `x` in `banned[y]`.
2. For request `(u, v)`, let `a = find(u)` and `b = find(v)`:
   - If `a == b`: already in the same group, so `true`.
   - If `b in banned[a]`: `false`.
   - Otherwise merge. Make `a` the root with the smaller ban set and attach it under `b`. For each `c` in `banned[a]`, replace `a` with `b` in `banned[c]` and add `c` to `banned[b]`. Then `true`.
3. The sets only ever hold current roots. When `a` stops being a root, every set that mentioned it is exactly `banned[c]` for some `c` in `banned[a]`, and those all get updated.

## Complexity

- **Time:** O(n + (R + Q) log R) expected (hash sets, path compression)
- **Space:** O(n + R)

## Edge Cases

- Already in the same group (directly or indirectly): success, even if it's a repeat of an earlier request
- A request that directly matches a restriction (example 3, request 1): banned, so false
- An indirect conflict through a chain (example 3, request 3): the ban was relabelled onto the merged roots, so it's still caught
- No restrictions: every request succeeds
- Duplicate restrictions: sets dedupe them
