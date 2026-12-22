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
    int dfs(TreeNode root) {
        if(root == null)
            return 0;

        int l = dfs(root.left);
        int r = dfs(root.right);

        return 1 + Math.max(l, r);
    }

    public TreeNode lcaDeepestLeaves(TreeNode root) {
        if(root==null || (root.left==null && root.right==null)) 
            return root;

        int l = dfs(root.left);
        int r = dfs(root.right);

        if(l>r) {
            return lcaDeepestLeaves(root.left);
        } else if(l<r) {
            return lcaDeepestLeaves(root.right);
        }

        return root;
    }
}
