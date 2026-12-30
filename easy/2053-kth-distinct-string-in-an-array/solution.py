from collections import Counter


class Solution:
    def kthDistinct(self, arr: list[str], k: int) -> str:
        """
        2053. Kth Distinct String in an Array
        Time: O(n * L)
        Space: O(n * L)
        """
        # A later copy can rule out an earlier string, so count everything first.
        count = Counter(arr)
        for s in arr:
            if count[s] == 1:
                k -= 1
                if k == 0:
                    return s
        return ""  # fewer than k distinct strings
