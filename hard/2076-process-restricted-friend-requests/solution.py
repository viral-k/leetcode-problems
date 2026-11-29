from typing import List


class Solution:
    def friendRequests(self, n: int, restrictions: List[List[int]], requests: List[List[int]]) -> List[bool]:
        """
        2076. Process Restricted Friend Requests
        Time: O(n + (R + Q) log R)
        Space: O(n + R)
        """
        parent = list(range(n))
        # banned[r] = roots that root r may never join (kept symmetric).
        banned = [set() for _ in range(n)]
        for x, y in restrictions:
            banned[x].add(y)
            banned[y].add(x)

        def find(x: int) -> int:
            root = x
            while parent[root] != root:
                root = parent[root]
            while parent[x] != root:
                parent[x], x = root, parent[x]
            return root

        result = []
        for u, v in requests:
            a, b = find(u), find(v)
            if a == b:
                result.append(True)
            elif b in banned[a]:
                result.append(False)
            else:
                # Small-to-large: relabel the smaller ban set onto the new root b.
                if len(banned[a]) > len(banned[b]):
                    a, b = b, a
                parent[a] = b
                for c in banned[a]:
                    banned[c].discard(a)
                    banned[c].add(b)
                    banned[b].add(c)
                banned[a] = set()
                result.append(True)
        return result
