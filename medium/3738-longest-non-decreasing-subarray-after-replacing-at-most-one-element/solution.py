from typing import List


class Solution:
    def longestSubarray(self, nums: List[int]) -> int:
        """
        3738. Longest Non-Decreasing Subarray After Replacing at Most One Element
        Time: O(n)
        Space: O(n)
        """
        n = len(nums)
        # left[i]: longest non-decreasing run ending at i
        # right[i]: longest non-decreasing run starting at i
        left = [1] * n
        for i in range(1, n):
            if nums[i - 1] <= nums[i]:
                left[i] = left[i - 1] + 1
        right = [1] * n
        for i in range(n - 2, -1, -1):
            if nums[i] <= nums[i + 1]:
                right[i] = right[i + 1] + 1

        best = 1
        for i in range(n):
            # Replace nums[i]. It can always extend the run on its left
            # (set it to that run's last value) or the run on its right.
            if i > 0:
                best = max(best, left[i - 1] + 1)
            if i < n - 1:
                best = max(best, right[i + 1] + 1)
            # It can join both runs when some value fits between their ends.
            if 0 < i < n - 1 and nums[i - 1] <= nums[i + 1]:
                best = max(best, left[i - 1] + 1 + right[i + 1])
        return best
