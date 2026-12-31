/**
 * 1791. Find Center of Star Graph
 * Time: O(1)
 * Space: O(1)
 */
class Solution {
    public int findCenter(int[][] edges) {
        // The center is on every edge; it's the node the first two share.
        int a = edges[0][0];
        return (a == edges[1][0] || a == edges[1][1]) ? a : edges[0][1];
    }
}
