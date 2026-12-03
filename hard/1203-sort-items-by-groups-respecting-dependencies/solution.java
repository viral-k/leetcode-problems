import java.util.*;

/**
 * 1203. Sort Items by Groups Respecting Dependencies
 * Time: O(n + m + E), E = total length of beforeItems
 * Space: O(n + m + E)
 */
class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Every ungrouped item becomes a group of its own.
        int[] g = group.clone();
        int groups = m;
        for (int i = 0; i < n; i++) {
            if (g[i] == -1) {
                g[i] = groups++;
            }
        }

        // Same-group dependencies order items; cross-group ones order groups.
        List<List<Integer>> itemAdj = new ArrayList<>();
        List<List<Integer>> groupAdj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            itemAdj.add(new ArrayList<>());
        }
        for (int i = 0; i < groups; i++) {
            groupAdj.add(new ArrayList<>());
        }
        int[] itemIn = new int[n];
        int[] groupIn = new int[groups];
        for (int i = 0; i < n; i++) {
            for (int j : beforeItems.get(i)) {
                if (g[j] == g[i]) {
                    itemAdj.get(j).add(i);
                    itemIn[i]++;
                } else {
                    groupAdj.get(g[j]).add(g[i]);
                    groupIn[g[i]]++;
                }
            }
        }

        int[] itemOrder = topo(itemAdj, itemIn);
        int[] groupOrder = topo(groupAdj, groupIn);
        if (itemOrder == null || groupOrder == null) {
            return new int[0];
        }

        // Buckets keep the item order; concatenating them in group order keeps
        // every group contiguous.
        List<List<Integer>> bucket = new ArrayList<>();
        for (int i = 0; i < groups; i++) {
            bucket.add(new ArrayList<>());
        }
        for (int i : itemOrder) {
            bucket.get(g[i]).add(i);
        }
        int[] out = new int[n];
        int k = 0;
        for (int gr : groupOrder) {
            for (int i : bucket.get(gr)) {
                out[k++] = i;
            }
        }
        return out;
    }

    // Kahn's algorithm; null if there is a cycle.
    private int[] topo(List<List<Integer>> adj, int[] indeg) {
        int size = adj.size();
        int[] order = new int[size];
        int head = 0, tail = 0;
        for (int v = 0; v < size; v++) {
            if (indeg[v] == 0) {
                order[tail++] = v;
            }
        }
        while (head < tail) {
            int u = order[head++];
            for (int v : adj.get(u)) {
                if (--indeg[v] == 0) {
                    order[tail++] = v;
                }
            }
        }
        return tail == size ? order : null;
    }
}
