/**
 * 2295. Replace Elements in an Array
 * Time: O(n + m)
 * Space: O(V), V = 10^6
 */
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        // Values are at most 10^6, so an array beats a HashMap here.
        int[] where = new int[1_000_001];
        for (int i = 0; i < nums.length; i++) {
            where[nums[i]] = i;
        }
        for (int[] op : operations) {
            int i = where[op[0]]; // stale entries for old values are never read again
            nums[i] = op[1];
            where[op[1]] = i;
        }
        return nums;
    }
}
