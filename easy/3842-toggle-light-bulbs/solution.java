import java.util.ArrayList;
import java.util.List;

/**
 * 3842. Toggle Light Bulbs
 * Time: O(n + 100)
 * Space: O(100)
 */
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101]; // on[b]: is bulb b on? (index 0 unused)
        for (int b : bulbs) {
            on[b] = !on[b];
        }
        // Reading the bulbs in order gives the answer already sorted.
        List<Integer> result = new ArrayList<>();
        for (int b = 1; b <= 100; b++) {
            if (on[b]) {
                result.add(b);
            }
        }
        return result;
    }
}
