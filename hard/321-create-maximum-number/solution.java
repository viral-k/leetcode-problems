/**
 * 321. Create Maximum Number
 * Time: O(k * (m + n + k^2)) worst case, far less in practice
 * Space: O(m + n + k)
 */
class Solution {
    public int[] maxNumber(int[] nums1, int[] nums2, int k) {
        int[] best = new int[k];
        int lo = Math.max(0, k - nums2.length), hi = Math.min(k, nums1.length);
        for (int t = lo; t <= hi; t++) {
            int[] cand = merge(pick(nums1, t), pick(nums2, k - t), k);
            if (greater(cand, 0, best, 0)) {
                best = cand;
            }
        }
        return best;
    }

    // Largest subsequence of length t, keeping order (monotonic stack).
    private int[] pick(int[] nums, int t) {
        int[] stack = new int[t];
        int top = 0, drop = nums.length - t;
        for (int d : nums) {
            while (drop > 0 && top > 0 && stack[top - 1] < d) {
                top--;
                drop--;
            }
            if (top < t) {
                stack[top++] = d;
            } else {
                drop--; // stack is full, so this digit is dropped
            }
        }
        return stack;
    }

    // Largest interleaving of a and b, keeping the order within each.
    private int[] merge(int[] a, int[] b, int k) {
        int[] out = new int[k];
        int i = 0, j = 0;
        for (int r = 0; r < k; r++) {
            // On equal heads, take from the side whose rest is larger,
            // so the better digits behind the tie become reachable sooner.
            out[r] = greater(a, i, b, j) ? a[i++] : b[j++];
        }
        return out;
    }

    // Is a[i..] lexicographically greater than b[j..]? A longer suffix wins a tie.
    private boolean greater(int[] a, int i, int[] b, int j) {
        while (i < a.length && j < b.length && a[i] == b[j]) {
            i++;
            j++;
        }
        return j == b.length || (i < a.length && a[i] > b[j]);
    }
}
