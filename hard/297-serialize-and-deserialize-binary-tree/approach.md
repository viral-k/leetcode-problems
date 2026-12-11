# Approach

**Tags:** `String`, `Tree`, `Depth-First Search`, `Breadth-First Search`, `Design`, `Binary Tree`

## Intuition

A list of values alone can't rebuild a tree, because different shapes give the same values. Writing a marker for every missing child fixes that: once each node's two child slots are recorded, the shape is fixed.

Level order (BFS) is the natural fit here. It is the same format LeetCode uses, and both directions run with a queue instead of recursion. That matters because the tree can be a chain of 10^4 nodes, which is deeper than Python's default recursion limit of 1000.

## Approach

**Serialize**
1. Empty tree: return `""`.
2. Write the root's value, then BFS from the root. For each node taken from the queue, write its left child and then its right child: the value if it exists (and enqueue it), `#` if it doesn't.
3. Cut off the trailing `#` tokens. They carry no information, and in a full tree they are the children of the whole last level, about half the output.
4. Join the tokens with commas.

**Deserialize**
1. Empty string: return `null`.
2. Split on commas. The first token is the root; put it in a queue.
3. Read the rest two tokens at a time. Each pair is the (left, right) of the next node in the queue, which matches the order serialize wrote them. A non-`#` token makes a new node and enqueues it.
4. When the tokens run out, every remaining child slot is null, which is exactly what the trimmed `#` tokens meant.

The queue only holds real nodes. Java's `ArrayDeque` rejects `null`, so the children are written straight from their parent instead of going through the queue.

## Complexity

- **Time:** O(n) for each direction. Every node is enqueued once and writes or reads at most two tokens.
- **Space:** O(n) for the string and the queue

## Edge Cases

- Empty tree: `""` round-trips to `null` (example 2)
- One node: serializes to just its value, with no `#` after it
- A left or right chain of 10^4 nodes: no recursion, so no stack overflow in either language. A chain takes about `2n` tokens, one `#` per node for the missing side.
- Negative values (down to -1000) and 0: `int(...)` and `Integer.parseInt` handle the minus sign, and `#` never collides with a number
- Duplicate values: the structure comes from token positions, not from the values, so duplicates don't matter
- A missing left child with a present right child (`[1,null,2]`): the `#` keeps the right child in its slot
