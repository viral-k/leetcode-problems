class Solution:
    def findFarmland(self, land: list[list[int]]) -> list[list[int]]:
        """
        1992. Find All Groups of Farmland
        Time: O(m * n)
        Space: O(1) extra besides the output
        """
        m, n = len(land), len(land[0])
        groups = []
        for r in range(m):
            for c in range(n):
                # A top-left corner is farmland with no farmland above or to the left.
                if not land[r][c] or (r and land[r - 1][c]) or (c and land[r][c - 1]):
                    continue
                # Groups are rectangles, so walking down the left edge and
                # along the top edge finds the opposite corner.
                r2, c2 = r, c
                while r2 + 1 < m and land[r2 + 1][c]:
                    r2 += 1
                while c2 + 1 < n and land[r][c2 + 1]:
                    c2 += 1
                groups.append([r, c, r2, c2])
        return groups
