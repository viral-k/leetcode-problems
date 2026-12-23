class Solution:
    def appealSum(self, s: str) -> int:
        """
        2262. Total Appeal of A String
        Time: O(n)
        Space: O(σ), σ = 26
        """
        n = len(s)
        last = {}  # letter -> index of its previous occurrence
        total = 0
        for i, ch in enumerate(s):
            # Count each distinct letter of a substring once, at its first
            # occurrence in it. s[i] is that first occurrence for every
            # substring starting after the previous ch and ending at i or later.
            total += (i - last.get(ch, -1)) * (n - i)
            last[ch] = i
        return total
