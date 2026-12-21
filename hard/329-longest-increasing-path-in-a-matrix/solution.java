import java.util.Arrays;

/**
 * 329. Longest Increasing Path in a Matrix
 * Time: O(m * n)
 * Space: O(m * n)
 */
class Solution {
    public int longestIncreasingPath(int[][] matrix) {
        int m = matrix.length, n = matrix[0].length;
        // Flatten the matrix with a border of -1 (all values are >= 0), so the
        // neighbours of i are i - 1, i + 1, i - w, i + w with no bounds checks.
        int w = n + 1;
        int[] a = new int[w * (m + 2)];
        Arrays.fill(a, -1);
        for (int r = 0; r < m; r++) {
            System.arraycopy(matrix[r], 0, a, (r + 1) * w, n);
        }
        int[] step = {-1, 1, -w, w};

        // larger[i]: neighbours with a larger value, i.e. the ways out of i
        int[] larger = new int[a.length];
        int[] queue = new int[m * n]; // each cell enters once
        int tail = 0;
        for (int i = w; i < a.length - w; i++) {
            if (a[i] < 0) {
                continue;
            }
            for (int s : step) {
                if (a[i + s] > a[i]) {
                    larger[i]++;
                }
            }
            if (larger[i] == 0) {
                queue[tail++] = i;
            }
        }

        // Peel the cells in layers (Kahn's algorithm). A cell is peeled in layer
        // k exactly when the longest increasing path starting at it has k cells.
        int head = 0, length = 0;
        while (head < tail) {
            length++;
            int layerEnd = tail;
            while (head < layerEnd) {
                int i = queue[head++];
                for (int s : step) {
                    // Border counts go from 0 to negative, never back to 0,
                    // so border cells are never added.
                    if (a[i + s] < a[i] && --larger[i + s] == 0) {
                        queue[tail++] = i + s;
                    }
                }
            }
        }
        return length;
    }
}
