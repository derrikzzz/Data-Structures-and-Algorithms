// LeetCode 563. Binary Tree Tilt
//
// The tilt of a node is |sum of its left subtree - sum of its right subtree|.
// A missing child counts as a subtree sum of 0.
// Return the sum of the tilts of every node in the tree.
//
// Example: root = [4,2,9,3,5,null,7] -> 15
//
// Constraints: 0 <= number of nodes <= 10^4; -1000 <= Node.val <= 1000
//
// Time: O(n) — each node visited once
// Space: O(h) — recursion stack, h = height of tree (O(n) worst case for a skewed tree)
public class Solution {
    public class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public int findTilt(TreeNode root) {
        return findTiltHelper(root)[1];
    }

    // returns int[] { subtreeSum, subtreeTilt }
    private int[] findTiltHelper(TreeNode node) {
        if (node == null) {
            return new int[]{0, 0};
        }

        int[] left = findTiltHelper(node.left);
        int[] right = findTiltHelper(node.right);

        int currentSum = left[0] + right[0] + node.val;
        int currentTilt = Math.abs(left[0] - right[0]) + left[1] + right[1];

        return new int[]{ currentSum, currentTilt };
    }
}
