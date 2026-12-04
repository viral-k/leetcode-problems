import java.util.*;

/**
 * 295. Find Median from Data Stream
 * Time: O(log n) per addNum, O(1) per findMedian
 * Space: O(n)
 */
class MedianFinder {
    // lo: max-heap with the smaller half, holding the extra element when the
    // count is odd. hi: min-heap with the larger half.
    private final PriorityQueue<Integer> lo = new PriorityQueue<>(Collections.reverseOrder());
    private final PriorityQueue<Integer> hi = new PriorityQueue<>();

    public MedianFinder() {
    }

    public void addNum(int num) {
        // Pass num through lo so the largest of the small half moves to hi,
        // which keeps every value in lo <= every value in hi.
        lo.offer(num);
        hi.offer(lo.poll());
        if (hi.size() > lo.size()) {
            lo.offer(hi.poll());
        }
    }

    public double findMedian() {
        if (lo.size() > hi.size()) {
            return lo.peek();
        }
        return (lo.peek() + hi.peek()) / 2.0;
    }
}
