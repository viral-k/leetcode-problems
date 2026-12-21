class Solution:
    def isPrefixString(self, s: str, words: list[str]) -> bool:
        """
        1961. Check If String Is a Prefix of Array
        Time: O(|s|)
        Space: O(1)
        """
        i = 0  # characters of s matched so far
        for word in words:
            if not s.startswith(word, i):
                return False
            i += len(word)
            if i == len(s):
                return True
        return False  # words ran out before s did
