class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        """
        3842. Toggle Light Bulbs
        Time: O(n + 100)
        Space: O(100)
        """
        on = [False] * 101  # on[b]: is bulb b on? (index 0 unused)
        for b in bulbs:
            on[b] = not on[b]
        # Reading the bulbs in order gives the answer already sorted.
        return [b for b in range(1, 101) if on[b]]
