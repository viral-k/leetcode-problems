/**
 * 3500. Minimum Cost to Divide Array Into Subarrays
 * Time: O(n)
 * Space: O(n)
 */
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1];
        long[] C = new long[n + 1];
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }
        // The k * i term: subarray i adds k * cost(subarray) once for itself and
        // once for each earlier subarray. Counted per subarray instead, the one
        // starting after prefix j pays k * (C[n] - C[j]): its own cost and all after.
        //
        // dp[r] = P[r] * C[r] + k * C[n] + min over j < r of (-C[j] * P[r] + dp[j] - k * C[j])
        // so each j is a line with slope -C[j], queried at x = P[r].
        // Slopes strictly decrease and queries strictly increase (all values >= 1),
        // so a monotone convex hull trick answers each query in amortized O(1).
        long[] slope = new long[n];
        long[] icpt = new long[n];
        int head = 0, tail = 0; // hull lines live in [head, tail)
        long dp = 0; // dp[0]: empty prefix
        for (int r = 1; r <= n; r++) {
            long m = -C[r - 1], b = dp - k * C[r - 1];
            while (tail - head >= 2 && useless(slope[tail - 2], icpt[tail - 2],
                    slope[tail - 1], icpt[tail - 1], m, b)) {
                tail--;
            }
            slope[tail] = m;
            icpt[tail] = b;
            tail++;
            long x = P[r];
            while (tail - head >= 2
                    && slope[head + 1] * x + icpt[head + 1] <= slope[head] * x + icpt[head]) {
                head++;
            }
            dp = P[r] * C[r] + k * C[n] + slope[head] * x + icpt[head];
        }
        return dp;
    }

    // l2 never wins once l3 overtakes l1 no later than l2 does. Intercept gaps
    // stay near 2 * 10^12 and slope gaps under 10^6, so the products fit in long.
    private boolean useless(long m1, long b1, long m2, long b2, long m3, long b3) {
        return (b3 - b1) * (m1 - m2) <= (b2 - b1) * (m1 - m3);
    }
}
