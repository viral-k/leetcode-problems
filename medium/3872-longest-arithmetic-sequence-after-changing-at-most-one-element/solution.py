from itertools import compress
from operator import ne, sub
from typing import List


class Solution:
    def longestArithmetic(self, nums: List[int]) -> int:
        """
        3872. Longest Arithmetic Sequence After Changing At Most One Element
        Time: O(n)
        Space: O(n)
        """
        n = len(nums)
        m = n - 1
        # Work on the differences: an arithmetic subarray of k elements is a
        # run of k - 1 equal differences. map/compress keep these passes in C.
        d = list(map(sub, nums[1:], nums))
        starts = [0, *compress(range(1, m), map(ne, d[1:], d))]
        runs = len(starts)
        lens = list(map(sub, starts[1:] + [m], starts))
        vals = list(map(d.__getitem__, starts))

        # Changing the element just past the longest run extends it by one.
        best = min(n, max(lens) + 2)

        # Changing the element between the last difference of run j and the
        # first of run j + 1 turns both into their average D. That only helps
        # when a neighbouring run is a single difference, so D can reach past it.
        for j in range(runs - 1):
            s = vals[j] + vals[j + 1]
            if s & 1:
                continue  # the average isn't an integer
            D = s >> 1
            total = 3  # two differences set to D, so three elements
            if lens[j] == 1 and j and vals[j - 1] == D:
                total += lens[j - 1]
            if lens[j + 1] == 1 and j + 2 < runs and vals[j + 2] == D:
                total += lens[j + 2]
            if total > best:
                best = total
        return best
