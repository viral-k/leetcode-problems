/**
 * 672. Bulb Switcher II
 * Time: O(1)
 * Space: O(1)
 */
class Solution {
    public int flipLights(int n, int presses) {
        // Only which buttons were pressed an odd number of times matters, and
        // bulbs 4 onward follow from bulbs 1 to 3, so try all 16 button subsets
        // and compare just the first min(n, 3) bulbs.
        int m = Math.min(n, 3);
        boolean[] seen = new boolean[1 << 4]; // states of bulbs 1..3 use bits 1..3
        int count = 0;
        for (int mask = 0; mask < 16; mask++) {
            int size = Integer.bitCount(mask);
            // Extra presses beyond the subset cancel in pairs.
            if (size > presses || (presses - size) % 2 != 0) {
                continue;
            }
            int state = 0;
            for (int j = 1; j <= m; j++) {
                int flip = mask & 1; // button 1: all bulbs
                if (j % 2 == 0) {
                    flip ^= mask >> 1 & 1; // button 2: even labels
                } else {
                    flip ^= mask >> 2 & 1; // button 3: odd labels
                }
                if (j % 3 == 1) {
                    flip ^= mask >> 3 & 1; // button 4: labels 3k + 1
                }
                state |= flip << j;
            }
            if (!seen[state]) {
                seen[state] = true;
                count++;
            }
        }
        return count;
    }
}
