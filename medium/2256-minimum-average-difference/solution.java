/**
 * 2256. Minimum Average Difference
 * Time: O(n)
 * Space: O(1)
 */
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0; // up to 10^10, past int
        for (int x : nums) {
            total += x;
        }
        long prefix = 0;
        long best = Long.MAX_VALUE;
        int bestI = 0;
        for (int i = 0; i < n; i++) {
            prefix += nums[i];
            long left = prefix / (i + 1);
            // The average of an empty suffix counts as 0.
            long right = i < n - 1 ? (total - prefix) / (n - i - 1) : 0;
            long diff = Math.abs(left - right);
            if (diff < best) { // strict, so ties keep the smaller index
                best = diff;
                bestI = i;
            }
        }
        return bestI;
    }
}
