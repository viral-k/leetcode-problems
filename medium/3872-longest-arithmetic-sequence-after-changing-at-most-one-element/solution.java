/**
 * 3872. Longest Arithmetic Sequence After Changing At Most One Element
 * Time: O(n)
 * Space: O(n)
 */
class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        // Work on the differences: an arithmetic subarray of k elements is a
        // run of k - 1 equal differences. Compress them into (value, length) runs.
        int[] vals = new int[n - 1];
        int[] lens = new int[n - 1];
        int runs = 0;
        for (int i = 0; i + 1 < n; i++) {
            int diff = nums[i + 1] - nums[i];
            if (runs > 0 && vals[runs - 1] == diff) {
                lens[runs - 1]++;
            } else {
                vals[runs] = diff;
                lens[runs] = 1;
                runs++;
            }
        }

        // Changing the element just past the longest run extends it by one.
        int longest = 0;
        for (int j = 0; j < runs; j++) {
            longest = Math.max(longest, lens[j]);
        }
        int best = Math.min(n, longest + 2);

        // Changing the element between the last difference of run j and the
        // first of run j + 1 turns both into their average D. That only helps
        // when a neighbouring run is a single difference, so D can reach past it.
        for (int j = 0; j + 1 < runs; j++) {
            int s = vals[j] + vals[j + 1];
            if ((s & 1) != 0) {
                continue; // the average isn't an integer
            }
            int d = s >> 1;
            int total = 3; // two differences set to d, so three elements
            if (lens[j] == 1 && j > 0 && vals[j - 1] == d) {
                total += lens[j - 1];
            }
            if (lens[j + 1] == 1 && j + 2 < runs && vals[j + 2] == d) {
                total += lens[j + 2];
            }
            best = Math.max(best, total);
        }
        return best;
    }
}
