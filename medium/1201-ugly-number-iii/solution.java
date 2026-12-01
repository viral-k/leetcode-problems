/**
 * 1201. Ugly Number III
 * Time: O(log R) with R = 2 * 10^9, plus three gcds
 * Space: O(1)
 */
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        // Every lcm is at most a * b * c <= 10^18, which fits in a long.
        long ab = lcm(a, b), ac = lcm(a, c), bc = lcm(b, c);
        long abc = lcm(ab, c);

        // Smallest x with count(x) >= n.
        long lo = 1, hi = 2_000_000_000L;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            // How many numbers in [1, mid] are divisible by a, b or c
            // (inclusion-exclusion).
            long count = mid / a + mid / b + mid / c
                    - mid / ab - mid / ac - mid / bc
                    + mid / abc;
            if (count >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return (int) lo;
    }

    private static long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    private static long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
}
