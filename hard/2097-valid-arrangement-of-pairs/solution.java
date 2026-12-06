import java.util.*;

/**
 * 2097. Valid Arrangement of Pairs
 * Time: O(m) expected
 * Space: O(m)
 */
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        // Each pair is an edge a -> b; the answer is an Eulerian path.
        Map<Integer, List<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> balance = new HashMap<>(); // out-degree minus in-degree
        for (int[] p : pairs) {
            adj.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);
            balance.merge(p[0], 1, Integer::sum);
            balance.merge(p[1], -1, Integer::sum);
        }

        // The path starts at the node with one extra outgoing edge, if any.
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : balance.entrySet()) {
            if (e.getValue() == 1) {
                start = e.getKey();
                break;
            }
        }

        // Hierholzer: a node goes into path once it has no unused edges, so
        // path is the walk in reverse.
        int m = pairs.length;
        int[] stack = new int[m + 1];
        int[] path = new int[m + 1];
        int top = 0, len = 0;
        stack[top++] = start;
        while (top > 0) {
            int u = stack[top - 1];
            List<Integer> out = adj.get(u);
            if (out != null && !out.isEmpty()) {
                stack[top++] = out.remove(out.size() - 1);
            } else {
                path[len++] = stack[--top];
            }
        }

        int[][] res = new int[m][];
        for (int i = 0; i < m; i++) {
            res[i] = new int[] {path[m - i], path[m - i - 1]};
        }
        return res;
    }
}
