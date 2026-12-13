class Solution:
    def replaceDigits(self, s: str) -> str:
        """
        1844. Replace All Digits with Characters
        Time: O(n)
        Space: O(n)
        """
        chars = list(s)
        for i in range(1, len(chars), 2):
            # shift(c, x): the letter x places after the original letter c
            chars[i] = chr(ord(chars[i - 1]) + int(chars[i]))
        return "".join(chars)
