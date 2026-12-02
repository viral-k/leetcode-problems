import java.util.List;

/**
 * 1202. Smallest String With Swaps
 * Time: O((n + m) α(n) + 26n)
 * Space: O(26n)
 */
class Solution {
    private int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        for (List<Integer> p : pairs) {
            int ra = find(p.get(0)), rb = find(p.get(1));
            if (ra != rb) parent[ra] = rb;
        }

        // Count letters per component instead of sorting (alphabet is 26).
        int[] root = new int[n];
        int[][] count = new int[n][];
        for (int i = 0; i < n; i++) {
            int r = find(i);
            root[i] = r;
            if (count[r] == null) count[r] = new int[26];
            count[r][s.charAt(i) - 'a']++;
        }

        // Hand out each component's letters in order, smallest index first.
        int[] ptr = new int[n];
        char[] out = new char[n];
        for (int i = 0; i < n; i++) {
            int r = root[i];
            int[] cnt = count[r];
            int c = ptr[r];
            while (cnt[c] == 0) c++;
            ptr[r] = c;
            cnt[c]--;
            out[i] = (char) ('a' + c);
        }
        return new String(out);
    }

    private int find(int x) {
        int r = x;
        while (parent[r] != r) r = parent[r];
        while (parent[x] != r) {
            int next = parent[x];
            parent[x] = r;
            x = next;
        }
        return r;
    }
}
