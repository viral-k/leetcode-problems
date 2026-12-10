class Solution:
    def matchReplacement(self, s: str, sub: str, mappings: list[list[str]]) -> bool:
        """
        2301. Match Substring After Replacement
        Time: O(n * m / w + k * m / w)
        Space: O(sigma * m / w)
        """
        m = len(sub)
        # pos[x]: positions j of sub with sub[j] == x
        pos = [0] * 128
        for j, ch in enumerate(sub):
            pos[ord(ch)] |= 1 << j
        # accept[c]: positions of sub that can become c
        accept = pos[:]
        for old, new in mappings:
            accept[ord(new)] |= pos[ord(old)]

        goal = 1 << (m - 1)
        state = 0
        for ch in s:
            # Extend every partial match, start a new one here, keep the valid ones.
            state = ((state << 1) | 1) & accept[ord(ch)]
            if state & goal:
                return True
        return False
