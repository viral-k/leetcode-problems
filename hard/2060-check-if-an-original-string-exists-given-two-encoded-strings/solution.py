class Solution:
    def possiblyEquals(self, s1: str, s2: str) -> bool:
        """
        2060. Check if an Original String Exists Given Two Encoded Strings
        Time: O(m * n * D / w), D = 2000 possible gaps, w = word size
        Space: O(m * n * D / w)
        """
        m, n = len(s1), len(s2)

        def numbers(s: str) -> list[list[tuple[int, int]]]:
            """For each index, the (end, value) of every number starting there."""
            out = [[] for _ in range(len(s) + 1)]
            for i in range(len(s)):
                j = i
                while j < len(s) and s[j].isdigit():
                    j += 1
                    out[i].append((j, int(s[i:j])))
            return out

        num1, num2 = numbers(s1), numbers(s2)

        # reach[i][j] is a bitset of gaps: bit ZERO + g is set when s1[:i] and
        # s2[:j] can agree so far with s1 decoded g characters further than s2.
        # Those g characters come from a number, so they can be any letters.
        # Only the string that is behind moves, so |g| never passes 999.
        ZERO = 1000
        reach = [[0] * (n + 1) for _ in range(m + 1)]
        reach[0][0] = 1 << ZERO
        for i in range(m + 1):
            for j in range(n + 1):
                gaps = reach[i][j]
                if not gaps:
                    continue
                ahead = gaps >> (ZERO + 1) << (ZERO + 1)  # s1 ahead, g > 0
                behind = gaps & ((1 << ZERO) - 1)         # s2 ahead, g < 0
                level = gaps >> ZERO & 1                  # g == 0

                if ahead and j < n:  # s2 catches up, so g goes down
                    if num2[j]:
                        for end, value in num2[j]:
                            reach[i][end] |= ahead >> value
                    else:
                        reach[i][j + 1] |= ahead >> 1
                if behind and i < m:  # s1 catches up, so g goes up
                    if num1[i]:
                        for end, value in num1[i]:
                            reach[end][j] |= behind << value
                    else:
                        reach[i + 1][j] |= behind << 1
                if level:
                    if num1[i]:
                        for end, value in num1[i]:
                            reach[end][j] |= 1 << (ZERO + value)
                    elif num2[j]:
                        for end, value in num2[j]:
                            reach[i][end] |= 1 << (ZERO - value)
                    elif i < m and j < n and s1[i] == s2[j]:
                        reach[i + 1][j + 1] |= 1 << ZERO
        return reach[m][n] >> ZERO & 1 == 1
