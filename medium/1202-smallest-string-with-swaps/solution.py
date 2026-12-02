from typing import List


class Solution:
    def smallestStringWithSwaps(self, s: str, pairs: List[List[int]]) -> str:
        """
        1202. Smallest String With Swaps
        Time: O((n + m) α(n) + 26n)
        Space: O(n)
        """
        n = len(s)
        parent = list(range(n))

        def find(x: int) -> int:
            root = x
            while parent[root] != root:
                root = parent[root]
            while parent[x] != root:
                parent[x], x = root, parent[x]
            return root

        for a, b in pairs:
            ra, rb = find(a), find(b)
            if ra != rb:
                parent[ra] = rb

        # Count letters per component instead of sorting (alphabet is 26).
        roots = [find(i) for i in range(n)]
        count = {}
        for i, r in enumerate(roots):
            if r not in count:
                count[r] = [0] * 26
            count[r][ord(s[i]) - 97] += 1

        # Hand out each component's letters in order, smallest index first.
        ptr = dict.fromkeys(count, 0)
        out = []
        for r in roots:
            cnt, c = count[r], ptr[r]
            while cnt[c] == 0:
                c += 1
            ptr[r] = c
            cnt[c] -= 1
            out.append(chr(97 + c))
        return "".join(out)
