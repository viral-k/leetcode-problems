# Decisions

Running log of non-trivial choices. Newest first.

## 2026-09-09 — Count Commas II: keep the threshold loop instead of the closed form

Part I (`3870`, `n <= 10^5`) could have been written as `max(0, n - 999)`,
since only one grouping threshold ever applies at that bound. Kept the general
loop `sum over k of max(0, n - 10^(3k) + 1)` in both parts instead.
Part II (`3871`, `n <= 10^15`) then needed no algorithm change, only a widened
return type. Tradeoff: a couple of extra lines in part I for a formula that
survives the constraint bump.

## 2026-09-09 — Added decisions.md and flow.md

Neither file existed. Started both from this session rather than backfilling
the ~190 existing problem folders, since per-problem reasoning already lives in
each `approach.md` and duplicating it here would add noise without adding
information. This log is for repo-level choices; algorithm choices stay in
`approach.md`.

## Standing conventions (recorded for context, decided earlier)

- **Two languages per problem, Python + Java.** Python for fast local
  validation, Java to force explicit integer-width decisions that Python hides.
  This is why several entries note "answer exceeds int32" — Python would never
  surface it.
- **READMEs are generated, never hand-edited.** `approach.md`'s `**Tags:**`
  line is the single source of truth for the topic tables. Editing a generated
  README by hand gets silently overwritten on the next `push.py`.
- **Wait for LeetCode acceptance before committing.** Solutions occasionally
  fail hidden tests; committing only after acceptance keeps "fix" commits out
  of the history.

## 2026-10-03 — Replaced an accepted solution (032) with a lower-space one

Problem 32 was already solved and committed (`18aafe6`, Jun 21) using the
stack-of-indices method: O(n) time, O(n) space. Swapped it for the two-pass
counter method at O(n) time, O(1) space, on the user's instruction to use the
optimal solution.

Rewriting an already-accepted solution is normally not worth the churn, but the
repo convention is to prefer the genuinely better complexity, and this is a
strict improvement with no cost to readability. The old version was kept as one
of the cross-check references during validation rather than discarded, which is
how the new one was confirmed on all 524,287 strings up to length 18.

Rule going forward: when a pasted problem already exists in the repo, say so and
check the committed solution rather than overwriting it silently.

## 2026-10-04 — Added scripts/fetch_problem.py (scaffold from a LeetCode link)

Problems were being added by pasting the statement text by hand. Added a script
that takes a URL or slug and pulls everything from LeetCode's public GraphQL
endpoint (`leetcode.com/graphql`, no auth for non-premium problems).

Chose GraphQL over scraping the HTML page because the page is JS-rendered, so
an HTTP fetch of it returns no description. The endpoint also returns the
official number, difficulty and the per-language method stubs, which removes
two recurring sources of error: guessing the folder number, and guessing the
method name on problems where the signature is not in the pasted text.

Written with only the standard library (`urllib`, `html`, `re`) so there is
nothing to install. HTML-to-markdown uses regex rather than a parser; the
input is machine-generated and consistent, and the conversion was checked
against 43 existing hand-written `problem.md` files.

Tradeoffs accepted: regex conversion will need a tweak if LeetCode changes its
markup; premium problems still have to be pasted by hand; and tables need
reformatting (the script warns in both cases). It deliberately does not touch
git or the READMEs, matching the existing split where only `push.py` does that.

Also noted, not fixed: `medium/0192-word-frequency` and
`easy/0628-maximum-product-of-three-numbers` use 4-digit padding, while
`CLAUDE.md` specifies 3. The script follows the documented convention, so it
would generate `192-` and `628-` for those two.

## 2026-10-11 — SQL problems get solution.sql only, and a `Database` tag

Problem 185 is a database problem, so there is no Python or Java solution to
write. Followed the existing precedent from `medium/0192-word-frequency`, which
is a shell problem and carries only `solution.sh`: the folder holds
`problem.md`, `approach.md` and `solution.sql`, and `update_readme.py` renders
the solution columns as `-` without complaint.

Tagged it `Database`, which LeetCode uses and this repo had not used before.
Introducing it mirrors how `Shell` entered the vocabulary. `fetch_problem.py`
filters LeetCode tags against tags already present in the repo, so it dropped
`Database` and warned; the tag is added by hand here and future database
problems will keep it automatically.

Validated the query by running it in sqlite3 against a Python reference rather
than reasoning about it: 7000 randomized cases, plus a check that swapping
`DENSE_RANK` for `RANK` or `ROW_NUMBER` actually breaks the given example. It
does, which is the point of the problem.

## 2026-10-18 — 1569 built the BST as a treap instead of recursive partitioning

The usual solution for 1569 recurses on the array, partitioning by the root at
each step: O(n^2) worst case (a sorted input is a chain), and in Python it
recurses n deep, which at the n = 1000 limit sits on the default recursion
limit and would need `setrecursionlimit` to be safe.

Used instead the fact that inserting a permutation into a BST produces exactly
the treap on (value, insertion index). That builds in O(n) with the right-spine
stack sweep over values 1..n, and subtree sizes come from a top-down interval
sweep because every subtree of a BST over 1..n spans a contiguous value range.
No recursion anywhere, and the answer reduces to one product of binomials.

Tradeoff: more reasoning to follow than the three-line recursion, and it relies
on the values being a permutation of 1..n. Both are stated in the constraints.
Validated the construction separately from the counting — the treap shape was
compared against literal repeated insertion on all 46233 permutations of size
<= 8 and on random and monotone inputs at n = 1000 — so the clever part is
checked independently of the combinatorics.

## 2026-10-30: publish the write-ups on yral.dev, not GitHub Pages

The repo was not indexed by Google at all, and github.com pages cannot be added
to Search Console. The user already owns yral.dev (Next.js static export on
Cloudflare Pages), so the site's build clones this repo and renders one page
per problem at `/leetcode/<leetcode-slug>`, with a sitemap entry dated by the
folder's last commit. That keeps this repo the single source and needs no copy
of the content in the site repo.

The LeetCode problem statements are not published on the site. They are
LeetCode's text, a copy would not rank against the original, and LeetCode has
sent takedowns over mirrored statements. `problem.md` stays in this repo
untouched. Tradeoff: the site needs a rebuild per push, done with a Cloudflare
deploy hook called from a GitHub Action.

## 2026-11-14 — 3364 uses a sorted prefix-sum window; Python sticks to bisect

The minimum positive sum ending at `j` comes from the largest prefix sum below
`P[j]` among the allowed starts `[j - r, j - l]`, so a sorted sliding window
beats trying every length (O(n log n) vs O(n * (r - l))). Java uses a TreeMap
multiset. Python uses `bisect` on a plain list instead of `sortedcontainers`,
which isn't installed locally and isn't used anywhere else in the repo; list
shifts make it O(n * r), which is negligible at n <= 100 and stated honestly.

## 2026-11-23 — Design-class problems put the docstring on the class

1352 is the first problem here whose LeetCode stub is a design class
(`ProductOfNumbers`) instead of `class Solution`. The `<num>. <Title>` /
Time / Space block goes in the class docstring (Python) and the javadoc above
the class (Java), since no single method represents the problem. Time is
stated per operation. `update_readme.get_complexity` scans the whole file, so
it still picks up the values; checked without regenerating any README.

## 2026-11-24 — Cross-check Java against Python by piping it to the JDK

Starting with 3411, `solution.java` is run on the same random cases as the
Python version, using the Homebrew JDK. The source and a small `Main` are fed
to `java --source 27 /dev/stdin`, so no harness file is created. Needs
`brew install openjdk`; `/usr/bin/java` is only a stub.

## 2026-11-25 — 3934 uses a suffix automaton instead of hashing

Binary search on the length plus rolling hashes is the expected solution:
O(n log n), and it can collide. The automaton is O(n) expected and compares
exactly. Tradeoff: more code and a hash map per state (about 2n maps; the Java
passes under -Xmx256m at n = 1e5). The fetched tags were left as they are.

## 2026-12-09 — 2301 uses Shift-And bitsets instead of checking every window

Checking every window is O(n·m), up to 25M character checks, which is slow in
Python. Shift-And keeps one acceptance mask per character (built from position
masks plus the mappings) and runs in O(n·m/64); n = m = 5000 takes about 2 ms
in Python. Tradeoff: the Java needs a hand-written multi-word shift over a long[].

## 2026-12-17 — 3872 compresses the differences into runs

The first accepted version kept left/right run lengths per element and took
1240 ms on LeetCode. Working on runs of equal differences moves most passes into
C (map/compress): 2x faster on random input, about 12x on long runs. Tradeoff:
the join condition at a run boundary is less obvious than the per-index version.

## 2026-12-18 — 3500 uses a monotone convex hull trick

The O(n^2) DP passes at n = 1000, but slopes and queries are both monotone, so
the hull gives O(n) for a few more lines. Li Chao tree rejected: it handles any
query order, which isn't needed here, and costs an extra log factor.

## 2026-12-19 — 329 uses a topological sort instead of memoized DFS

Both are O(m·n), but one path can cover all 40,000 cells, far past Python's
recursion limit. Peeling cells in layers needs no recursion. Tradeoff: an extra
pass to count larger neighbours. The first version used the 2D matrix and beat
only 16% on LeetCode; a flat array with a -1 border is 2.5-3.7x faster locally.
A DP over cells in sorted order was about as fast, but adds a log factor.

## 2026-12-21 — 2060 stores gap sets as bitsets

The state is (i, j, length gap), up to about 3.4M in total. In Python each
(i, j) keeps its gaps as one big int, so reading a number is a single shift.
Memoized recursion over single gaps was the alternative; it does the same work
one state at a time. Tradeoff: the Java uses a plain boolean array instead, so
the two versions look different.

## 2026-12-29: 3530 uses numpy in Python

The subset DP is about 92 million transitions at n = 22. That runs in about
0.2 s in Java, but a plain Python loop would take minutes. The Python fills one
popcount layer at a time with numpy (0.25 s worst case). This is the first
solution in the repo that imports numpy. LeetCode's Python 3 has it, but
locally only python3.14 does. Tradeoff: the Python and Java code look different.
