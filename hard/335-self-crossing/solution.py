class Solution:
    def isSelfCrossing(self, distance: list[int]) -> bool:
        """
        335. Self Crossing
        Time: O(n)
        Space: O(1)
        """
        d = distance
        for i in range(3, len(d)):
            # Move i hits move i - 3: it reaches past the parallel move two back,
            # and the move between them doesn't clear move i - 3.
            if d[i] >= d[i - 2] and d[i - 1] <= d[i - 3]:
                return True
            # Move i lands on move i - 4: they lie on the same line, and
            # together they cover the move between them.
            if i >= 4 and d[i - 1] == d[i - 3] and d[i] + d[i - 4] >= d[i - 2]:
                return True
            # Move i hits move i - 5, after the spiral started shrinking inward.
            if (
                i >= 5
                and d[i - 2] >= d[i - 4]
                and d[i - 3] >= d[i - 1] >= d[i - 3] - d[i - 5]
                and d[i] >= d[i - 2] - d[i - 4]
            ):
                return True
        return False
