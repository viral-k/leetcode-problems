import java.util.Arrays;

/**
 * 3983. Subsequence After One Replacement
 * Time: O(n + m)
 * Space: O(n)
 */
class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length(), m = t.length();
        // suf[j]: latest start in t such that t[suf[j]:] contains s[j:], or -1
        int[] suf = new int[n + 1];
        Arrays.fill(suf, -1);
        suf[n] = m;
        int end = m - 1;
        for (int j = n - 1; j >= 0; j--) {
            while (end >= 0 && t.charAt(end) != s.charAt(j)) {
                end--;
            }
            if (end < 0) {
                break;
            }
            suf[j] = end--;
        }

        int used = 0; // characters of t taken by s[:i], matched greedily
        for (int i = 0; i < n; i++) {
            // Wildcard at i: a free character of t must sit between the two parts.
            if (used < suf[i + 1]) {
                return true;
            }
            while (used < m && t.charAt(used) != s.charAt(i)) {
                used++;
            }
            if (used == m) {
                return false;
            }
            used++;
        }
        return false;
    }
}
