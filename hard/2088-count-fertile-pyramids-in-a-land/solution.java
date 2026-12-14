/**
 * 2088. Count Fertile Pyramids in a Land
 * Time: O(m * n)
 * Space: O(n)
 */
class Solution {
    public int countPyramids(int[][] grid) {
        // Pyramids grow downward, so build from the bottom row up.
        // Inverse pyramids are the same thing with the rows read top-down.
        return count(grid, true) + count(grid, false);
    }

    private int count(int[][] grid, boolean bottomUp) {
        int m = grid.length, n = grid[0].length;
        int total = 0;
        int[] below = new int[n + 2]; // padded so columns -1 and n read as 0
        int[] cur = new int[n + 2];
        for (int k = 0; k < m; k++) {
            int[] row = grid[bottomUp ? m - 1 - k : k];
            for (int c = 1; c <= n; c++) {
                if (row[c - 1] == 1) {
                    // Tallest pyramid with its apex here: one more than the
                    // shortest of the three cells under it.
                    int h = 1 + Math.min(below[c - 1], Math.min(below[c], below[c + 1]));
                    cur[c] = h;
                    total += h - 1; // heights 2..h are all valid plots
                } else {
                    cur[c] = 0;
                }
            }
            int[] tmp = below;
            below = cur;
            cur = tmp;
        }
        return total;
    }
}
