# Approach

**Tags:** `Depth-First Search`, `Breadth-First Search`, `Topological Sort`

## Intuition

There are two orderings to find. Inside a group, items have to follow their dependencies. Between groups, each group is one contiguous block, so a dependency from an item in group A to an item in group B forces block A before block B.

That gives two separate graphs:

- an **item graph** with the edges `j → i` where `j` and `i` share a group
- a **group graph** with an edge `group[j] → group[i]` for every dependency that crosses groups

Items with `group = -1` don't fit either picture until each one gets its own fresh group. After that, every item belongs to exactly one group, and an ungrouped item is just a block of size 1.

If both graphs have a topological order, listing the groups in group order and each group's items in item order meets every rule. An edge inside a group is respected by the item order, and an edge between groups by the block order. If either graph has a cycle, there's no valid order: a cycle of items inside one group can't be ordered, and a cycle of groups can't be laid out as contiguous blocks.

## Approach

1. Give each item with `group[i] == -1` a new group id `m, m + 1, ...`.
2. For every `j` in `beforeItems[i]`: if the groups match, add item edge `j → i`. Otherwise add group edge `group[j] → group[i]`.
3. Topologically sort both graphs with Kahn's algorithm. If either one can't place every node, return `[]`.
4. Walk the item order and append each item to its group's bucket. The buckets keep the item order.
5. Concatenate the buckets in group order.

## Complexity

- **Time:** O(n + m + E), where `E` is the total length of `beforeItems`
- **Space:** O(n + m + E)

## Edge Cases

- No ungrouped items and no dependencies: any order with the groups kept together works
- Empty groups: they're nodes with no items, so they sort fine and add nothing to the output
- A cycle inside one group (`a` before `b` before `a`, same group): the item sort fails
- A cycle across groups that has no cycle between items (example 2): 4 depends on 3 and 6 depends on 4 inside group 0, and group 0 also has to come before and after group 1 through other items. Only the group sort catches it.
- Several dependencies between the same two groups: duplicate group edges just raise the in-degree several times, and Kahn's algorithm takes them back off one by one
