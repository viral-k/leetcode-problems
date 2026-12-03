from collections import deque


class Solution:
    def sortItems(self, n: int, m: int, group: list[int], beforeItems: list[list[int]]) -> list[int]:
        """
        1203. Sort Items by Groups Respecting Dependencies
        Time: O(n + m + E), E = total length of beforeItems
        Space: O(n + m + E)
        """
        # Every ungrouped item becomes a group of its own.
        g = group[:]
        groups = m
        for i in range(n):
            if g[i] == -1:
                g[i] = groups
                groups += 1

        # Same-group dependencies order items; cross-group ones order groups.
        item_adj = [[] for _ in range(n)]
        item_in = [0] * n
        group_adj = [[] for _ in range(groups)]
        group_in = [0] * groups
        for i in range(n):
            for j in beforeItems[i]:
                if g[j] == g[i]:
                    item_adj[j].append(i)
                    item_in[i] += 1
                else:
                    group_adj[g[j]].append(g[i])
                    group_in[g[i]] += 1

        def topo(adj: list[list[int]], indeg: list[int]) -> list[int]:
            q = deque(v for v in range(len(adj)) if indeg[v] == 0)
            order = []
            while q:
                u = q.popleft()
                order.append(u)
                for v in adj[u]:
                    indeg[v] -= 1
                    if indeg[v] == 0:
                        q.append(v)
            return order if len(order) == len(adj) else []

        item_order = topo(item_adj, item_in)
        group_order = topo(group_adj, group_in)
        if not item_order or not group_order:
            return []

        # Buckets keep the item order; concatenating them in group order keeps
        # every group contiguous.
        bucket = [[] for _ in range(groups)]
        for i in item_order:
            bucket[g[i]].append(i)
        return [i for gr in group_order for i in bucket[gr]]
