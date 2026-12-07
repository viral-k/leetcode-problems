/**
 * 2086. Minimum Number of Food Buckets to Feed the Hamsters
 * Time: O(n)
 * Space: O(1)
 */
class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;
        int last = -2; // index of the most recent bucket
        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) != 'H' || last == i - 1) {
                continue; // empty cell, or already fed from the left
            }
            // A bucket on the right can also feed the next hamster.
            if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                last = i + 1;
            } else if (i > 0 && hamsters.charAt(i - 1) == '.') {
                last = i - 1;
            } else {
                return -1;
            }
            buckets++;
        }
        return buckets;
    }
}
