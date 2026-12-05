/**
 * 3561. Resulting String After Adjacent Removals
 * Time: O(n)
 * Space: O(n)
 */
class Solution {
    public String resultingString(String s) {
        char[] stack = new char[s.length()];
        int top = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            // Consecutive in a circular alphabet, in either order.
            int d = top > 0 ? ((c - stack[top - 1]) % 26 + 26) % 26 : 0;
            if (d == 1 || d == 25) {
                top--;
            } else {
                stack[top++] = c;
            }
        }
        return new String(stack, 0, top);
    }
}
