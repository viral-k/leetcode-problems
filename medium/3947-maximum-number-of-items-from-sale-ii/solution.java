import java.util.Arrays;

/**
 * 3947. Maximum Number of Items From Sale II
 * Time: O(n log n)
 * Space: O(n)
 */
class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int maxF = 0;
        long q = Long.MAX_VALUE; // cheapest single copy
        for (int[] it : items) {
            maxF = Math.max(maxF, it[0]);
            q = Math.min(q, it[1]);
        }
        int[] cnt = new int[maxF + 1];
        for (int[] it : items) cnt[it[0]]++;
        // multiples[f] = number of items whose factor is a multiple of f.
        int[] multiples = new int[maxF + 1];
        for (int f = 1; f <= maxF; f++) {
            if (cnt[f] == 0) continue;
            for (int m = f; m <= maxF; m += f) multiples[f] += cnt[m];
        }

        // The first g_i copies of item i are "doubles": cost p_i, worth 2.
        long[][] doubles = new long[items.length][];
        int d = 0;
        for (int[] it : items) {
            int g = multiples[it[0]] - 1;
            if (g > 0) doubles[d++] = new long[]{it[1], g};
        }
        doubles = Arrays.copyOf(doubles, d);
        Arrays.sort(doubles, (a, b) -> Long.compare(a[0], b[0]));

        long left = budget, t = 0;
        for (long[] db : doubles) {
            long p = db[0];
            if (p > 2 * q || p > left) break; // no longer beats two singles, or unaffordable
            long k = Math.min(db[1], left / p);
            t += k;
            left -= k * p;
        }
        // Can exceed Integer.MAX_VALUE in theory (2 * budget); LeetCode's stub returns int.
        return (int) (2 * t + left / q);
    }
}
