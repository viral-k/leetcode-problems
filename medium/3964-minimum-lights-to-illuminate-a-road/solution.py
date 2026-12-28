class Solution:
    def minLights(self, lights: list[int]) -> int:
        """
        3964. Minimum Lights to Illuminate a Road
        Time: O(n)
        Space: O(n)
        """
        n = len(lights)
        # Mark each working bulb's range in a difference array.
        diff = [0] * (n + 1)
        for i, v in enumerate(lights):
            if v:
                diff[max(0, i - v)] += 1
                diff[min(n - 1, i + v) + 1] -= 1

        added = 0
        lit = 0  # working bulbs covering position i (running prefix sum)
        i = 0
        while i < n:
            lit += diff[i]
            if lit > 0:
                i += 1
                continue
            # Leftmost dark position: a new bulb at i + 1 lights i..i + 2, the
            # farthest right any bulb covering i can reach.
            added += 1
            if i + 1 < n:
                lit += diff[i + 1]
            if i + 2 < n:
                lit += diff[i + 2]
            i += 3
        return added
