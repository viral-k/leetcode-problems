from typing import List


class Solution:
    def maximumSaleItems(self, items: List[List[int]], budget: int) -> int:
        """
        3947. Maximum Number of Items From Sale II
        Time: O(n log n)
        Space: O(n)
        """
        max_f = max(f for f, _ in items)
        cnt = [0] * (max_f + 1)
        for f, _ in items:
            cnt[f] += 1
        # multiples[f] = number of items whose factor is a multiple of f.
        multiples = [0] * (max_f + 1)
        for f in range(1, max_f + 1):
            if cnt[f]:
                multiples[f] = sum(cnt[m] for m in range(f, max_f + 1, f))

        q = min(p for _, p in items)  # cheapest single copy
        # The first g_i copies of item i are "doubles": cost p_i, worth 2.
        doubles = sorted((p, multiples[f] - 1) for f, p in items if multiples[f] > 1)

        left, t = budget, 0
        for p, g in doubles:
            if p > 2 * q or p > left:  # no longer beats two singles, or unaffordable
                break
            k = min(g, left // p)
            t += k
            left -= k * p
        return 2 * t + left // q
