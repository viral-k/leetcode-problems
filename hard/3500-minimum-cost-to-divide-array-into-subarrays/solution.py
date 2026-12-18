from collections import deque
from itertools import accumulate
from typing import List


class Solution:
    def minimumCost(self, nums: List[int], cost: List[int], k: int) -> int:
        """
        3500. Minimum Cost to Divide Array Into Subarrays
        Time: O(n)
        Space: O(n)
        """
        n = len(nums)
        P = list(accumulate(nums, initial=0))
        C = list(accumulate(cost, initial=0))
        # The k * i term: subarray i adds k * cost(subarray) once for itself and
        # once for each earlier subarray. Counted per subarray instead, the one
        # starting after prefix j pays k * (C[n] - C[j]): its own cost and all after.
        #
        # dp[r] = min over j < r of dp[j] + P[r] * (C[r] - C[j]) + k * (C[n] - C[j])
        #       = P[r] * C[r] + k * C[n] + min over j of (-C[j] * P[r] + dp[j] - k * C[j])
        # so each j is a line with slope -C[j], queried at x = P[r].
        # Slopes strictly decrease and queries strictly increase (all values >= 1),
        # so a monotone convex hull trick answers each query in amortized O(1).
        hull = deque()  # lines (slope, intercept), slopes decreasing

        def useless(l1, l2, l3) -> bool:
            # l2 never wins once l3 overtakes l1 no later than l2 does.
            return (l3[1] - l1[1]) * (l1[0] - l2[0]) <= (l2[1] - l1[1]) * (l1[0] - l3[0])

        dp = 0  # dp[0]: empty prefix
        for r in range(1, n + 1):
            line = (-C[r - 1], dp - k * C[r - 1])
            while len(hull) >= 2 and useless(hull[-2], hull[-1], line):
                hull.pop()
            hull.append(line)
            x = P[r]
            while len(hull) >= 2 and hull[1][0] * x + hull[1][1] <= hull[0][0] * x + hull[0][1]:
                hull.popleft()
            m, b = hull[0]
            dp = P[r] * C[r] + k * C[n] + m * x + b
        return dp
