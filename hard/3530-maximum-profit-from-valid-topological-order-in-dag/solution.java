import java.util.Arrays;

/**
 * 3530. Maximum Profit from Valid Topological Order in DAG
 * Time: O(2^n * n)
 * Space: O(2^n)
 */
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] pre = new int[n]; // pre[v]: bitmask of v's direct predecessors
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        // dp[mask]: best profit with exactly the nodes of mask in positions
        // 1..|mask|, or -1 if mask can't be a valid prefix. Profits stay under
        // 2.6 * 10^7, so int is enough.
        int size = 1 << n;
        int[] dp = new int[size];
        Arrays.fill(dp, -1);
        dp[0] = 0;
        // Every subset of mask is a smaller number, so dp[mask] is final here.
        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] < 0) {
                continue;
            }
            int position = Integer.bitCount(mask) + 1;
            for (int v = 0; v < n; v++) {
                // v can go next if it isn't placed yet and its predecessors are.
                if ((mask >> v & 1) == 0 && (pre[v] & ~mask) == 0) {
                    int next = mask | 1 << v;
                    dp[next] = Math.max(dp[next], dp[mask] + score[v] * position);
                }
            }
        }
        return dp[size - 1];
    }
}
