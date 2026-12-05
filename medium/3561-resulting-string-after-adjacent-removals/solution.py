class Solution:
    def resultingString(self, s: str) -> str:
        """
        3561. Resulting String After Adjacent Removals
        Time: O(n)
        Space: O(n)
        """
        stack = []
        for c in s:
            # Consecutive in a circular alphabet, in either order.
            if stack and (ord(c) - ord(stack[-1])) % 26 in (1, 25):
                stack.pop()
            else:
                stack.append(c)
        return "".join(stack)
