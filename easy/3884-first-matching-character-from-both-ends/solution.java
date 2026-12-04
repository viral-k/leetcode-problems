/**
 * 3884. First Matching Character From Both Ends
 * Time: O(n)
 * Space: O(1)
 */
class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        // i and n - 1 - i compare the same pair, so the first half (with the
        // middle, for odd n) is enough.
        for (int i = 0; i < (n + 1) / 2; i++) {
            if (s.charAt(i) == s.charAt(n - 1 - i)) {
                return i;
            }
        }
        return -1;
    }
}
