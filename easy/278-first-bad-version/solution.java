/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

/**
 * 278. First Bad Version
 * Time: O(log n)
 * Space: O(1)
 */
public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        // Invariant: the first bad version is in [lo, hi].
        int lo = 1, hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2; // (lo + hi) / 2 overflows near 2^31 - 1
            if (isBadVersion(mid)) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }
}
