/**
 * 335. Self Crossing
 * Time: O(n)
 * Space: O(1)
 */
class Solution {
    public boolean isSelfCrossing(int[] distance) {
        int[] d = distance;
        for (int i = 3; i < d.length; i++) {
            // Move i hits move i - 3: it reaches past the parallel move two back,
            // and the move between them doesn't clear move i - 3.
            if (d[i] >= d[i - 2] && d[i - 1] <= d[i - 3]) {
                return true;
            }
            // Move i lands on move i - 4: they lie on the same line, and
            // together they cover the move between them.
            if (i >= 4 && d[i - 1] == d[i - 3] && d[i] + d[i - 4] >= d[i - 2]) {
                return true;
            }
            // Move i hits move i - 5, after the spiral started shrinking inward.
            if (i >= 5
                    && d[i - 2] >= d[i - 4]
                    && d[i - 1] <= d[i - 3]
                    && d[i - 1] >= d[i - 3] - d[i - 5]
                    && d[i] >= d[i - 2] - d[i - 4]) {
                return true;
            }
        }
        return false;
    }
}
