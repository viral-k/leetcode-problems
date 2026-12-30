import java.util.HashMap;
import java.util.Map;

/**
 * 2053. Kth Distinct String in an Array
 * Time: O(n * L)
 * Space: O(n * L)
 */
class Solution {
    public String kthDistinct(String[] arr, int k) {
        // A later copy can rule out an earlier string, so count everything first.
        Map<String, Integer> count = new HashMap<>();
        for (String s : arr) {
            count.merge(s, 1, Integer::sum);
        }
        for (String s : arr) {
            if (count.get(s) == 1 && --k == 0) {
                return s;
            }
        }
        return ""; // fewer than k distinct strings
    }
}
