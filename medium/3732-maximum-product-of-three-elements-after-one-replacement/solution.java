/**
 * 3732. Maximum Product of Three Elements After One Replacement
 * Time: O(n)
 * Space: O(1)
 */
class Solution {
    public long maxProduct(int[] nums) {
        // The two largest absolute values; the replacement supplies the third
        // factor as +10^5 or -10^5, whichever makes the product non-negative.
        long first = 0, second = 0;
        for (int v : nums) {
            long x = Math.abs(v);
            if (x > first) {
                second = first;
                first = x;
            } else if (x > second) {
                second = x;
            }
        }
        return first * second * 100_000L; // up to 10^15, so long
    }
}
