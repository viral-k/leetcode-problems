/**
 * 2301. Match Substring After Replacement
 * Time: O(n * m / w + k * m / w)
 * Space: O(sigma * m / w)
 */
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        int m = sub.length();
        int words = (m + 63) >>> 6;
        // pos[x]: positions j of sub with sub[j] == x
        long[][] pos = new long[128][words];
        for (int j = 0; j < m; j++) {
            pos[sub.charAt(j)][j >>> 6] |= 1L << j;
        }
        // accept[c]: positions of sub that can become c
        long[][] accept = new long[128][];
        for (int c = 0; c < 128; c++) {
            accept[c] = pos[c].clone();
        }
        for (char[] map : mappings) {
            long[] from = pos[map[0]];
            long[] to = accept[map[1]];
            for (int w = 0; w < words; w++) {
                to[w] |= from[w];
            }
        }

        long[] state = new long[words];
        int goalWord = (m - 1) >>> 6;
        long goalBit = 1L << (m - 1);
        for (int i = 0; i < s.length(); i++) {
            long[] mask = accept[s.charAt(i)];
            // Shift the whole bitset left by one, carrying across words.
            for (int w = words - 1; w > 0; w--) {
                state[w] = ((state[w] << 1) | (state[w - 1] >>> 63)) & mask[w];
            }
            // The | 1 starts a new match at this character.
            state[0] = ((state[0] << 1) | 1L) & mask[0];
            if ((state[goalWord] & goalBit) != 0) {
                return true;
            }
        }
        return false;
    }
}
