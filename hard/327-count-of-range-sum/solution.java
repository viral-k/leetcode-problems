/**
 * 327. Count of Range Sum
 * Time: O(n log n)
 * Space: O(n)
 */
class Solution {
    private long[] pre;
    private long[] buf;
    private int lower, upper;

    public int countRangeSum(int[] nums, int lower, int upper) {
        int n = nums.length;
        // S(i, j) = pre[j + 1] - pre[i], so count pairs a < b of prefix sums
        // with lower <= pre[b] - pre[a] <= upper. Sums reach about 2 * 10^14.
        pre = new long[n + 1];
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] + nums[i];
        }
        buf = new long[n + 1];
        this.lower = lower;
        this.upper = upper;
        return solve(0, n + 1);
    }

    // Count valid pairs inside pre[lo, hi), then leave that range sorted.
    private int solve(int lo, int hi) {
        if (hi - lo <= 1) {
            return 0;
        }
        int mid = (lo + hi) >>> 1;
        int count = solve(lo, mid) + solve(mid, hi);
        // Both halves are sorted. As the right value p grows, the window of
        // left values in [p - upper, p - lower] only slides right.
        int from = lo, to = lo;
        for (int j = mid; j < hi; j++) {
            while (from < mid && pre[from] < pre[j] - upper) {
                from++;
            }
            while (to < mid && pre[to] <= pre[j] - lower) {
                to++;
            }
            count += to - from;
        }
        // Standard merge of the two sorted halves.
        int i = lo, j = mid, k = lo;
        while (i < mid || j < hi) {
            buf[k++] = (j == hi || (i < mid && pre[i] <= pre[j])) ? pre[i++] : pre[j++];
        }
        System.arraycopy(buf, lo, pre, lo, hi - lo);
        return count;
    }
}
