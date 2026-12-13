/**
 * 1844. Replace All Digits with Characters
 * Time: O(n)
 * Space: O(n)
 */
class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        for (int i = 1; i < chars.length; i += 2) {
            // shift(c, x): the letter x places after the original letter c
            chars[i] = (char) (chars[i - 1] + (chars[i] - '0'));
        }
        return new String(chars);
    }
}
