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
    int maxSum;

    public int solve(TreeNode root) {
        if(root == null) 
            return 0;

        int l = solve(root.left);
        int r = solve(root.right);

        int neeche_path_mil_gaya = l + r + root.val;
        int koi_ek_acha = Math.max(l, r) + root.val;
        int only_root_acha = root.val;

        maxSum = Math.max(Math.max(Math.max(maxSum, neeche_path_mil_gaya), koi_ek_acha), only_root_acha);

        return Math.max(only_root_acha, koi_ek_acha);
    }
    public int maxPathSum(TreeNode root) {
        maxSum = Integer.MIN_VALUE;

        solve(root);

        return maxSum;
    }
}
