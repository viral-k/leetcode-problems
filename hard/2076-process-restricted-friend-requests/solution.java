import java.util.HashSet;
import java.util.Set;

/**
 * 2076. Process Restricted Friend Requests
 * Time: O(n + (R + Q) log R)
 * Space: O(n + R)
 */
class Solution {
    private int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        // banned[r] = roots that root r may never join (kept symmetric).
        Set<Integer>[] banned = new Set[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            banned[i] = new HashSet<>();
        }
        for (int[] r : restrictions) {
            banned[r[0]].add(r[1]);
            banned[r[1]].add(r[0]);
        }

        boolean[] result = new boolean[requests.length];
        for (int j = 0; j < requests.length; j++) {
            int a = find(requests[j][0]), b = find(requests[j][1]);
            if (a == b) {
                result[j] = true;
            } else if (banned[a].contains(b)) {
                result[j] = false;
            } else {
                // Small-to-large: relabel the smaller ban set onto the new root b.
                if (banned[a].size() > banned[b].size()) {
                    int t = a; a = b; b = t;
                }
                parent[a] = b;
                for (int c : banned[a]) {
                    banned[c].remove(a);
                    banned[c].add(b);
                    banned[b].add(c);
                }
                banned[a] = new HashSet<>();
                result[j] = true;
            }
        }
        return result;
    }

    private int find(int x) {
        int root = x;
        while (parent[root] != root) root = parent[root];
        while (parent[x] != root) {
            int next = parent[x];
            parent[x] = root;
            x = next;
        }
        return root;
    }
}
