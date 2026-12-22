import java.util.Arrays;

/**
 * 3545. Minimum Deletions for At Most K Distinct Characters
 * Time: O(n + σ log σ), σ = 26
 * Space: O(σ)
 */
class Solution {
    public int minDeletion(String s, int k) {
        int[] counts = new int[26];
        for (char ch : s.toCharArray()) {
            counts[ch - 'a']++;
        }
        // Keep the k most frequent letters and delete every copy of the rest.
        // After sorting, the letters that appear sit in the last `distinct` slots.
        Arrays.sort(counts);
        int distinct = 0;
        for (int c : counts) {
            if (c > 0) {
                distinct++;
            }
        }
        int deletions = 0;
        for (int i = 26 - distinct; i < 26 - k; i++) {
            deletions += counts[i];
        }
        return deletions;
    }
}
