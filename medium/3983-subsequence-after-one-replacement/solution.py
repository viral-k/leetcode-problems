class Solution:
    def canMakeSubsequence(self, s: str, t: str) -> bool:
        """
        3983. Subsequence After One Replacement
        Time: O(n + m)
        Space: O(n)
        """
        n, m = len(s), len(t)
        # suf[j]: latest start in t such that t[suf[j]:] contains s[j:], or -1
        suf = [-1] * (n + 1)
        suf[n] = m
        end = m
        for j in range(n - 1, -1, -1):
            end = t.rfind(s[j], 0, end)
            if end < 0:
                break
            suf[j] = end

        used = 0  # characters of t taken by s[:i], matched greedily
        for i in range(n):
            # Wildcard at i: a free character of t must sit between the two parts.
            if used < suf[i + 1]:
                return True
            pos = t.find(s[i], used)
            if pos < 0:
                return False
            used = pos + 1
        return False
