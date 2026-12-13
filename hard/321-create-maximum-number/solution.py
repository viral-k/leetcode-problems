class Solution:
    def maxNumber(self, nums1: list[int], nums2: list[int], k: int) -> list[int]:
        """
        321. Create Maximum Number
        Time: O(k * (m + n + k^2)) worst case, far less in practice
        Space: O(m + n + k)
        """
        # Digits are 0-9, so each array becomes a string. String slices and
        # comparisons run in C, which keeps the suffix comparisons in merge cheap.
        s1 = "".join(map(str, nums1))
        s2 = "".join(map(str, nums2))

        def pick(s: str, t: int) -> str:
            """Largest subsequence of length t, keeping order (monotonic stack)."""
            drop = len(s) - t
            stack = []
            for d in s:
                while drop and stack and stack[-1] < d:
                    stack.pop()
                    drop -= 1
                stack.append(d)
            return "".join(stack[:t])

        def merge(a: str, b: str) -> str:
            """Largest interleaving of a and b, keeping the order within each."""
            out = []
            i = j = 0
            while i < len(a) or j < len(b):
                # On equal heads, take from the side whose rest is larger,
                # so the better digits behind the tie become reachable sooner.
                if a[i:] > b[j:]:
                    out.append(a[i])
                    i += 1
                else:
                    out.append(b[j])
                    j += 1
            return "".join(out)

        best = ""
        for t in range(max(0, k - len(s2)), min(k, len(s1)) + 1):
            best = max(best, merge(pick(s1, t), pick(s2, k - t)))
        return [int(c) for c in best]
