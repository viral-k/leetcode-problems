import heapq


class MedianFinder:
    """
    295. Find Median from Data Stream
    Time: O(log n) per addNum, O(1) per findMedian
    Space: O(n)
    """

    def __init__(self):
        # lo: max-heap (negated) with the smaller half, holding the extra
        # element when the count is odd. hi: min-heap with the larger half.
        self.lo = []
        self.hi = []

    def addNum(self, num: int) -> None:
        # Pass num through lo so the largest of the small half moves to hi,
        # which keeps every value in lo <= every value in hi.
        heapq.heappush(self.hi, -heapq.heappushpop(self.lo, -num))
        if len(self.hi) > len(self.lo):
            heapq.heappush(self.lo, -heapq.heappop(self.hi))

    def findMedian(self) -> float:
        if len(self.lo) > len(self.hi):
            return float(-self.lo[0])
        return (-self.lo[0] + self.hi[0]) / 2
