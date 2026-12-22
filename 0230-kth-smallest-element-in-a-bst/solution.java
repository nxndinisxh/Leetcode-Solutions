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
    int count;
    int ans;

    public void inorderTraversal(TreeNode root, int k) {
        if(root == null || count >= k)
            return;
        
        inorderTraversal(root.left, k);

        if(count >= k) 
            return;
        
        count++;

        if(count == k){
            ans = root.val;
            return;
        }

        inorderTraversal(root.right, k);
    }

    public int kthSmallest(TreeNode root, int k) {
        count = 0;
        inorderTraversal(root, k);

        return ans;
    }
}
