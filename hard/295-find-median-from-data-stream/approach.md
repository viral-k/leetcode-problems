# Approach

**Tags:** `Two Pointers`, `Design`, `Sorting`, `Heap (Priority Queue)`

## Intuition

The median only depends on the one or two values in the middle. Split the numbers into a smaller half and a larger half, and the middle values are the largest of the small half and the smallest of the large half. Those are exactly the tops of a max-heap and a min-heap.

So keep:

- `lo`, a max-heap with the smaller half
- `hi`, a min-heap with the larger half

Two rules hold after every insert. Every value in `lo` is `<=` every value in `hi`, and `lo` has either the same number of elements as `hi` or one more. Then the median is `lo`'s top when the count is odd, and the mean of the two tops when it's even.

## Approach

1. `addNum(num)`:
   - push `num` into `lo`, then move `lo`'s largest value to `hi`. Whatever `num` was, the boundary between the halves stays correct.
   - if `hi` is now bigger than `lo`, move `hi`'s smallest value back to `lo`
2. `findMedian()`: return `lo`'s top if `lo` is bigger, otherwise `(lo top + hi top) / 2`.

Python's `heapq` only has a min-heap, so `lo` stores negated values.

## Complexity

- **Time:** O(log n) per `addNum`, O(1) per `findMedian`
- **Space:** O(n)

## Follow-up

- **All values in `[0, 100]`:** keep a count for each of the 101 values. `addNum` is O(1), and `findMedian` walks the counts to the middle rank, which is O(101) = O(1).
- **99% of values in `[0, 100]`:** the same counts, plus a count of values below 0 and a sorted list (or the two heaps) for values above 100. The middle rank almost always falls inside the counted range, and the rare outliers only matter when it doesn't.

## Edge Cases

- One element: it sits in `lo` and is the median
- Duplicates: the rules use `<=`, so equal values can sit on either side
- Negative numbers: Python stores `-num` in `lo`, so every read of `lo[0]` has to be negated back
- Even count: the mean of two `int`s can be a `.5`. Java divides by `2.0` so it doesn't truncate. The sum is at most `2 * 10^5`, so it can't overflow.
- Inserting a number much smaller or larger than everything else: it passes through `lo` first, so it always lands on the right side
