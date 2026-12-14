class Solution:
    def countPyramids(self, grid: list[list[int]]) -> int:
        """
        2088. Count Fertile Pyramids in a Land
        Time: O(m * n)
        Space: O(n)
        """
        n = len(grid[0])

        def count(rows) -> int:
            """Pyramids whose apex row comes after the base rows in `rows`."""
            total = 0
            below = [0] * (n + 2)  # padded so columns -1 and n read as 0
            for row in rows:
                cur = [0] * (n + 2)
                for c in range(1, n + 1):
                    if row[c - 1]:
                        # Tallest pyramid with its apex here: one more than the
                        # shortest of the three cells under it.
                        h = 1 + min(below[c - 1], below[c], below[c + 1])
                        cur[c] = h
                        total += h - 1  # heights 2..h are all valid plots
                below = cur
            return total

        # Pyramids grow downward, so build from the bottom row up.
        # Inverse pyramids are the same thing on the grid read top-down.
        return count(reversed(grid)) + count(grid)
