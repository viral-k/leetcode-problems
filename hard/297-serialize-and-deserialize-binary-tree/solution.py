from collections import deque


# Definition for a binary tree node.
# class TreeNode(object):
#     def __init__(self, x):
#         self.val = x
#         self.left = None
#         self.right = None


class Codec:
    """
    297. Serialize and Deserialize Binary Tree
    Time: O(n) for both serialize and deserialize
    Space: O(n)
    """

    def serialize(self, root):
        """Encodes a tree to a single string."""
        if root is None:
            return ""
        out = [str(root.val)]
        last = 1  # length of out up to the last real value, to trim trailing '#'
        queue = deque([root])
        while queue:
            node = queue.popleft()
            for child in (node.left, node.right):
                if child is None:
                    out.append("#")
                else:
                    out.append(str(child.val))
                    last = len(out)
                    queue.append(child)
        return ",".join(out[:last])

    def deserialize(self, data):
        """Decodes your encoded data to tree."""
        if not data:
            return None
        vals = data.split(",")
        root = TreeNode(int(vals[0]))
        queue = deque([root])
        i = 1
        # Tokens come in pairs (left, right) for each node in BFS order.
        # Missing tokens at the end were trimmed '#', so they mean null.
        while i < len(vals):
            node = queue.popleft()
            if vals[i] != "#":
                node.left = TreeNode(int(vals[i]))
                queue.append(node.left)
            i += 1
            if i < len(vals) and vals[i] != "#":
                node.right = TreeNode(int(vals[i]))
                queue.append(node.right)
            i += 1
        return root
