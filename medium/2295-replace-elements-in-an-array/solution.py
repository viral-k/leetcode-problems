class Solution:
    def arrayChange(self, nums: list[int], operations: list[list[int]]) -> list[int]:
        """
        2295. Replace Elements in an Array
        Time: O(n + m)
        Space: O(n)
        """
        where = {x: i for i, x in enumerate(nums)}
        for old, new in operations:
            i = where[old]  # stale entries for old values are never read again
            nums[i] = new
            where[new] = i
        return nums
