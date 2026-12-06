from collections import defaultdict


class Solution:
    def validArrangement(self, pairs: list[list[int]]) -> list[list[int]]:
        """
        2097. Valid Arrangement of Pairs
        Time: O(m) expected
        Space: O(m)
        """
        # Each pair is an edge a -> b; the answer is an Eulerian path.
        adj = defaultdict(list)
        balance = defaultdict(int)  # out-degree minus in-degree
        for a, b in pairs:
            adj[a].append(b)
            balance[a] += 1
            balance[b] -= 1

        # The path starts at the node with one extra outgoing edge, if any.
        start = pairs[0][0]
        for node, d in balance.items():
            if d == 1:
                start = node
                break

        # Hierholzer: a node goes into path once it has no unused edges, so
        # path is the walk in reverse.
        stack = [start]
        path = []
        while stack:
            u = stack[-1]
            if adj[u]:
                stack.append(adj[u].pop())
            else:
                path.append(stack.pop())
        path.reverse()
        return [[path[i], path[i + 1]] for i in range(len(path) - 1)]
