class Solution:
    def longestIncreasingPath(self, matrix: list[list[int]]) -> int:
        """
        329. Longest Increasing Path in a Matrix
        Time: O(m * n)
        Space: O(m * n)
        """
        # Flatten the matrix with a border of -1 (all values are >= 0), so the
        # neighbours of i are i - 1, i + 1, i - w, i + w with no bounds checks.
        w = len(matrix[0]) + 1
        a = [-1] * w
        for row in matrix:
            a += row
            a.append(-1)
        a += [-1] * w

        # larger[i]: neighbours with a larger value, i.e. the ways out of i.
        # zip lines each cell up with its left, right, upper and lower neighbour.
        larger = [0] * w
        larger += [
            (l > v) + (r > v) + (u > v) + (d > v) if v >= 0 else 0
            for v, l, r, u, d in zip(a[w:-w], a[w - 1:], a[w + 1:], a, a[2 * w:])
        ]
        larger += [0] * w

        # Peel the cells in layers (Kahn's algorithm). A cell is peeled in layer
        # k exactly when the longest increasing path starting at it has k cells.
        layer = [i for i, v in enumerate(a) if v >= 0 and not larger[i]]
        length = 0
        while layer:
            length += 1
            following = []
            for i in layer:
                v = a[i]
                for j in (i - 1, i + 1, i - w, i + w):
                    if a[j] < v:
                        # Border counts go from 0 to negative, never back to 0,
                        # so border cells are never added.
                        larger[j] -= 1
                        if not larger[j]:
                            following.append(j)
            layer = following
        return length
