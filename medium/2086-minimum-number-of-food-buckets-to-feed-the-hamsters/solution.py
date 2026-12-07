class Solution:
    def minimumBuckets(self, hamsters: str) -> int:
        """
        2086. Minimum Number of Food Buckets to Feed the Hamsters
        Time: O(n)
        Space: O(1)
        """
        n = len(hamsters)
        buckets = 0
        last = -2  # index of the most recent bucket
        for i, c in enumerate(hamsters):
            if c != 'H' or last == i - 1:
                continue  # empty cell, or already fed from the left
            # A bucket on the right can also feed the next hamster.
            if i + 1 < n and hamsters[i + 1] == '.':
                last = i + 1
            elif i > 0 and hamsters[i - 1] == '.':
                last = i - 1
            else:
                return -1
            buckets += 1
        return buckets
