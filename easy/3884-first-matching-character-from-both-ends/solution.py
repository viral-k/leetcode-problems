class Solution:
    def firstMatchingIndex(self, s: str) -> int:
        """
        3884. First Matching Character From Both Ends
        Time: O(n)
        Space: O(1)
        """
        n = len(s)
        # i and n - 1 - i compare the same pair, so the first half (with the
        # middle, for odd n) is enough.
        for i in range((n + 1) // 2):
            if s[i] == s[n - 1 - i]:
                return i
        return -1
