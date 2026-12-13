import java.util.ArrayDeque;
import java.util.Deque;

public class Solution {
    public class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    public boolean isSymmetric(TreeNode root) {
        return root == null || isMirror(root.left, root.right);
    }

    private boolean isMirror(TreeNode a, TreeNode b) {
        if (a == null && b == null) {
            return true;
        }

        if (a == null || b == null) {
            return false;
        }

        return a.val == b.val
                    && isMirror(a.left, b.right) 
                    && isMirror(a.right, b.left);
    }

    public boolean isSymmetricIterative(TreeNode root) {
        
        if (root == null) {
            return true;
        }

        Deque<TreeNode[]> stack = new ArrayDeque<>();
        stack.push(new TreeNode[]{root.left, root.right});

        while (!stack.isEmpty()) {
            TreeNode[] pair = stack.pop();
            TreeNode a = pair[0];
            TreeNode b = pair[1];

            if (a == null && b == null) {
                continue;
            }

            if (a == null || b == null) {
                return false;
            }

            if (a.val != b.val) {
                return false;
            }

            stack.push(new TreeNode[]{a.right, b.left});
            stack.push(new TreeNode[]{a.left, b.right});
        }

        return true;
    }
}
