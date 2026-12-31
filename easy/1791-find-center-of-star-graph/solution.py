from typing import List


class Solution:
    def findCenter(self, edges: List[List[int]]) -> int:
        """
        1791. Find Center of Star Graph
        Time: O(1)
        Space: O(1)
        """
        # The center is on every edge; it's the node the first two share.
        a, b = edges[0]
        return a if a in edges[1] else b
