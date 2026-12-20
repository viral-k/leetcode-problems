from typing import List


class Solution:
    def subArrayRanges(self, nums: List[int]) -> int:
        """
        2104. Sum of Subarray Ranges
        Time: O(n)
        Space: O(n)
        """
        n = len(nums)

        def sum_extreme(is_max: bool) -> int:
            # Sum over subarrays of their max (or min). Each popped j owns
            # (j - left) * (i - j) subarrays; ties use one strict side.
            total, stack = 0, []
            for i in range(n + 1):
                while stack and (
                    i == n
                    or (nums[stack[-1]] <= nums[i] if is_max else nums[stack[-1]] >= nums[i])
                ):
                    j = stack.pop()
                    left = stack[-1] if stack else -1
                    total += nums[j] * (j - left) * (i - j)
                stack.append(i)
            return total

        return sum_extreme(True) - sum_extreme(False)
