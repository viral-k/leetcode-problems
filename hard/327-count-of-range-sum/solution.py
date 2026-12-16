from bisect import bisect_left, bisect_right
from itertools import accumulate


class Solution:
    def countRangeSum(self, nums: list[int], lower: int, upper: int) -> int:
        """
        327. Count of Range Sum
        Time: O(n log^2 n), from a bisect per element per level
        Space: O(n)
        """
        # S(i, j) = pre[j + 1] - pre[i], so count pairs a < b of prefix sums
        # with lower <= pre[b] - pre[a] <= upper.
        pre = list(accumulate(nums, initial=0))

        def solve(lo: int, hi: int) -> int:
            """Count valid pairs inside pre[lo:hi], then leave that slice sorted."""
            if hi - lo <= 1:
                return 0
            mid = (lo + hi) // 2
            count = solve(lo, mid) + solve(mid, hi)
            # Every left index comes before every right index, and the left half
            # is sorted, so each right value p needs left values in
            # [p - upper, p - lower].
            left = pre[lo:mid]
            for p in pre[mid:hi]:
                count += bisect_right(left, p - lower) - bisect_left(left, p - upper)
            # Both halves are sorted runs, which Timsort merges in linear time.
            pre[lo:hi] = sorted(pre[lo:hi])
            return count

        return solve(0, len(pre))
