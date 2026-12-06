# Approach

**Tags:** `Array`, `Depth-First Search`, `Graph`

## Intuition

Treat each pair `[a, b]` as a directed edge `a → b`. A valid arrangement uses every edge exactly once, and each one starts where the previous one ended. That's an Eulerian path through the graph, and the problem guarantees one exists.

Where the path starts follows from the degrees. Every node in the middle of the path is entered and left the same number of times. The start is left once more than it's entered. So:

- if some node has `out - in = 1`, the path has to start there
- otherwise every node is balanced, the path is a circuit, and any node with an outgoing edge works

Hierholzer's algorithm finds the path. Walk unused edges until you get stuck. Being stuck can only happen at the end of the path. Then back up and splice in a detour from any node that still has unused edges. Done with a stack, each node is added to the output when it runs out of edges, so the output comes out in reverse order.

## Approach

1. Build adjacency lists and `out - in` for every node, using a hash map because values go up to `10^9`.
2. Start at the node with `out - in = 1` if there is one, otherwise at `pairs[0][0]`.
3. Push the start onto a stack. Repeat while the stack isn't empty:
   - if the top node still has an unused edge, remove it and push its target
   - otherwise pop the node and append it to `path`
4. Reverse `path` to get the node sequence. Each pair of consecutive nodes is one edge of the answer.

## Complexity

- **Time:** O(m) expected for `m` pairs (hash map operations)
- **Space:** O(m)

## Edge Cases

- A circuit (example 2): no node is unbalanced, so the path starts at `pairs[0][0]` and ends back there
- Branching (example 3, node 1 has two outgoing edges): a naive walk could take `1 → 3` first and get stuck. Hierholzer splices the `1 → 2 → 1` loop in where it belongs.
- One pair: the answer is that pair
- Long chains with `10^5` edges: the stack is explicit, so there's no recursion limit to hit in Python or stack overflow in Java
- Pairs are distinct, so consecutive nodes in the final sequence always identify one edge
