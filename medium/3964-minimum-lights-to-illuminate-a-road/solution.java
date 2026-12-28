/**
 * 3964. Minimum Lights to Illuminate a Road
 * Time: O(n)
 * Space: O(n)
 */
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        // Mark each working bulb's range in a difference array.
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                diff[Math.max(0, i - v)]++;
                diff[Math.min(n - 1, i + v) + 1]--;
            }
        }

        int added = 0;
        int lit = 0; // working bulbs covering position i (running prefix sum)
        int i = 0;
        while (i < n) {
            lit += diff[i];
            if (lit > 0) {
                i++;
                continue;
            }
            // Leftmost dark position: a new bulb at i + 1 lights i..i + 2, the
            // farthest right any bulb covering i can reach.
            added++;
            if (i + 1 < n) {
                lit += diff[i + 1];
            }
            if (i + 2 < n) {
                lit += diff[i + 2];
            }
            i += 3;
        }
        return added;
    }
}
