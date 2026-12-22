from collections import Counter


class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        """
        3545. Minimum Deletions for At Most K Distinct Characters
        Time: O(n + σ log σ), σ = 26
        Space: O(σ)
        """
        # Keep the k most frequent letters and delete every copy of the rest.
        counts = sorted(Counter(s).values())
        drop = max(0, len(counts) - k)
        return sum(counts[:drop])
