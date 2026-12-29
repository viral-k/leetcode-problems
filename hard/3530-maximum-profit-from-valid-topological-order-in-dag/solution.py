from typing import List

import numpy as np


class Solution:
    def maxProfit(self, n: int, edges: List[List[int]], score: List[int]) -> int:
        """
        3530. Maximum Profit from Valid Topological Order in DAG
        Time: O(2^n * n)
        Space: O(2^n)
        """
        pre = [0] * n  # pre[v]: bitmask of v's direct predecessors
        for u, v in edges:
            pre[v] |= 1 << u

        size = 1 << n
        popcount = np.zeros(size, np.int8)
        for b in range(n):
            popcount[1 << b : 2 << b] = popcount[: 1 << b] + 1

        # dp[mask]: best profit with exactly the nodes of mask in positions
        # 1..|mask|. Masks that can't be a valid prefix stay hugely negative.
        # Profits stay under 2.6 * 10^7, so int32 is enough.
        NEG = -(1 << 30)
        dp = np.full(size, NEG, np.int32)
        dp[0] = 0
        # Masks of size k depend only on masks of size k - 1, so fill a whole
        # popcount layer at once.
        for k in range(1, n + 1):
            layer = np.flatnonzero(popcount == k).astype(np.int32)
            best = np.full(layer.size, NEG, np.int32)
            for v in range(n):
                # v can sit at position k if v and all its predecessors are in mask.
                need = pre[v] | 1 << v
                ok = (layer & need) == need
                cand = dp[layer ^ (1 << v)] + score[v] * k
                np.maximum(best, np.where(ok, cand, NEG), out=best)
            dp[layer] = best
        return int(dp[size - 1])
