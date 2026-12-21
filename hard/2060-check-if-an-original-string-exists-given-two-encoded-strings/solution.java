/**
 * 2060. Check if an Original String Exists Given Two Encoded Strings
 * Time: O(m * n * D), D = 2000 possible gaps
 * Space: O(m * n * D)
 */
class Solution {
    private static final int ZERO = 1000;

    public boolean possiblyEquals(String s1, String s2) {
        int m = s1.length(), n = s2.length();
        // reach[i][j][ZERO + g]: s1[:i] and s2[:j] can agree so far with s1
        // decoded g characters further than s2. Those g characters come from a
        // number, so they can be any letters. Only the string that is behind
        // moves, so |g| never passes 999.
        boolean[][][] reach = new boolean[m + 1][n + 1][2 * ZERO + 1];
        reach[0][0][ZERO] = true;
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                for (int g = -ZERO; g <= ZERO; g++) {
                    if (!reach[i][j][ZERO + g]) {
                        continue;
                    }
                    boolean digit1 = i < m && Character.isDigit(s1.charAt(i));
                    boolean digit2 = j < n && Character.isDigit(s2.charAt(j));
                    if (g < 0 || (g == 0 && digit1)) { // s1 moves, so g goes up
                        if (digit1) {
                            int value = 0;
                            for (int e = i; e < m && Character.isDigit(s1.charAt(e)); e++) {
                                value = value * 10 + s1.charAt(e) - '0';
                                reach[e + 1][j][ZERO + g + value] = true;
                            }
                        } else if (i < m) {
                            reach[i + 1][j][ZERO + g + 1] = true;
                        }
                    } else if (g > 0 || digit2) { // s2 moves, so g goes down
                        if (digit2) {
                            int value = 0;
                            for (int e = j; e < n && Character.isDigit(s2.charAt(e)); e++) {
                                value = value * 10 + s2.charAt(e) - '0';
                                reach[i][e + 1][ZERO + g - value] = true;
                            }
                        } else if (j < n) {
                            reach[i][j + 1][ZERO + g - 1] = true;
                        }
                    } else if (i < m && j < n && s1.charAt(i) == s2.charAt(j)) {
                        reach[i + 1][j + 1][ZERO] = true;
                    }
                }
            }
        }
        return reach[m][n][ZERO];
    }
}
