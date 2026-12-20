/**
 * 2104. Sum of Subarray Ranges
 * Time: O(n)
 * Space: O(n)
 */
class Solution {
    public long subArrayRanges(int[] nums) {
        return sumExtreme(nums, true) - sumExtreme(nums, false);
    }

    // Sum over subarrays of their max (or min). Each popped j owns
    // (j - left) * (i - j) subarrays; ties use one strict side.
    private long sumExtreme(int[] nums, boolean isMax) {
        int n = nums.length;
        int[] stack = new int[n];
        int top = 0;
        long total = 0;
        for (int i = 0; i <= n; i++) {
            while (top > 0 && (i == n
                    || (isMax ? nums[stack[top - 1]] <= nums[i] : nums[stack[top - 1]] >= nums[i]))) {
                int j = stack[--top];
                int left = top > 0 ? stack[top - 1] : -1;
                total += (long) nums[j] * (j - left) * (i - j);
            }
            if (i < n) stack[top++] = i;
        }
        return total;
    }
}
