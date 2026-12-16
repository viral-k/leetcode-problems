/**
 * 3738. Longest Non-Decreasing Subarray After Replacing at Most One Element
 * Time: O(n)
 * Space: O(n)
 */
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        // left[i]: longest non-decreasing run ending at i
        // right[i]: longest non-decreasing run starting at i
        int[] left = new int[n];
        int[] right = new int[n];
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = nums[i - 1] <= nums[i] ? left[i - 1] + 1 : 1;
        }
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = nums[i] <= nums[i + 1] ? right[i + 1] + 1 : 1;
        }

        int best = 1;
        for (int i = 0; i < n; i++) {
            // Replace nums[i]. It can always extend the run on its left
            // (set it to that run's last value) or the run on its right.
            if (i > 0) {
                best = Math.max(best, left[i - 1] + 1);
            }
            if (i < n - 1) {
                best = Math.max(best, right[i + 1] + 1);
            }
            // It can join both runs when some value fits between their ends.
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                best = Math.max(best, left[i - 1] + 1 + right[i + 1]);
            }
        }
        return best;
    }
}
