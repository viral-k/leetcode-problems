class Solution:
    def flipLights(self, n: int, presses: int) -> int:
        """
        672. Bulb Switcher II
        Time: O(1)
        Space: O(1)
        """
        # Only which buttons were pressed an odd number of times matters, and
        # bulbs 4 onward follow from bulbs 1 to 3, so try all 16 button subsets
        # and compare just the first min(n, 3) bulbs.
        m = min(n, 3)
        seen = set()
        for mask in range(16):
            size = mask.bit_count()
            # Extra presses beyond the subset cancel in pairs.
            if size > presses or (presses - size) % 2:
                continue
            state = 0
            for j in range(1, m + 1):
                flip = mask & 1  # button 1: all bulbs
                if j % 2 == 0:
                    flip ^= mask >> 1 & 1  # button 2: even labels
                else:
                    flip ^= mask >> 2 & 1  # button 3: odd labels
                if j % 3 == 1:
                    flip ^= mask >> 3 & 1  # button 4: labels 3k + 1
                state |= flip << j
            seen.add(state)
        return len(seen)
