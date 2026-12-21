/**
 * 1961. Check If String Is a Prefix of Array
 * Time: O(|s|)
 * Space: O(1)
 */
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0; // characters of s matched so far
        for (String word : words) {
            if (!s.startsWith(word, i)) {
                return false;
            }
            i += word.length();
            if (i == s.length()) {
                return true;
            }
        }
        return false; // words ran out before s did
    }
}
