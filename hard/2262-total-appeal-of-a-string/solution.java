import java.util.Arrays;

/**
 * 2262. Total Appeal of A String
 * Time: O(n)
 * Space: O(σ), σ = 26
 */
class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26]; // index of each letter's previous occurrence
        Arrays.fill(last, -1);
        long total = 0; // up to about 26 * n^2 / 2, past int
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            // Count each distinct letter of a substring once, at its first
            // occurrence in it. s[i] is that first occurrence for every
            // substring starting after the previous c and ending at i or later.
            total += (long) (i - last[c]) * (n - i);
            last[c] = i;
        }
        return total;
    }
}
