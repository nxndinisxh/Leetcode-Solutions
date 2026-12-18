/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if (subRoot == null) return true;
        if (root == null) return false;

        Queue<TreeNode> q = new ArrayDeque<>();
        q.offer(root);

        while (!q.isEmpty()) {
            TreeNode node = q.poll();

            if (node.val == subRoot.val && sameTree(node, subRoot)) {
                return true;
            }

            if (node.left != null) q.offer(node.left);
            if (node.right != null) q.offer(node.right);
        }

        return false;
    }

    private boolean sameTree(TreeNode a, TreeNode b) {
        if (a == null || b == null) {
            return a == b;
        }

        return a.val == b.val
            && sameTree(a.left, b.left)
            && sameTree(a.right, b.right);
    }
}

