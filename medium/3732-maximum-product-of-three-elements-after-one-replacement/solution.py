from typing import List


class Solution:
    def maxProduct(self, nums: List[int]) -> int:
        """
        3732. Maximum Product of Three Elements After One Replacement
        Time: O(n)
        Space: O(1)
        """
        # The two largest absolute values; the replacement supplies the third
        # factor as +10^5 or -10^5, whichever makes the product non-negative.
        first = second = 0
        for x in nums:
            x = abs(x)
            if x > first:
                first, second = x, first
            elif x > second:
                second = x
        return first * second * 100_000
