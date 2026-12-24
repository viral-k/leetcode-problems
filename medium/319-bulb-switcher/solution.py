from math import isqrt


class Solution:
    def bulbSwitch(self, n: int) -> int:
        """
        319. Bulb Switcher
        Time: O(1)
        Space: O(1)
        """
        # Bulb k is toggled once per divisor of k, so it stays on only if k has
        # an odd number of divisors, i.e. k is a perfect square. Count squares <= n.
        return isqrt(n)
