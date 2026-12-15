import java.util.*;

/**
 * 1992. Find All Groups of Farmland
 * Time: O(m * n)
 * Space: O(1) extra besides the output
 */
class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length, n = land[0].length;
        List<int[]> groups = new ArrayList<>();
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                // A top-left corner is farmland with no farmland above or to the left.
                if (land[r][c] == 0
                        || (r > 0 && land[r - 1][c] == 1)
                        || (c > 0 && land[r][c - 1] == 1)) {
                    continue;
                }
                // Groups are rectangles, so walking down the left edge and
                // along the top edge finds the opposite corner.
                int r2 = r, c2 = c;
                while (r2 + 1 < m && land[r2 + 1][c] == 1) {
                    r2++;
                }
                while (c2 + 1 < n && land[r][c2 + 1] == 1) {
                    c2++;
                }
                groups.add(new int[] {r, c, r2, c2});
            }
        }
        return groups.toArray(new int[0][]);
    }
}
