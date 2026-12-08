class Solution:
    def minimumAverageDifference(self, nums: list[int]) -> int:
        """
        2256. Minimum Average Difference
        Time: O(n)
        Space: O(1)
        """
        n = len(nums)
        total = sum(nums)
        prefix = 0
        best, best_i = float('inf'), 0
        for i, x in enumerate(nums):
            prefix += x
            left = prefix // (i + 1)
            # The average of an empty suffix counts as 0.
            right = (total - prefix) // (n - i - 1) if i < n - 1 else 0
            diff = abs(left - right)
            if diff < best:  # strict, so ties keep the smaller index
                best, best_i = diff, i
        return best_i
