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
    public TreeNode solve(Map<Integer, Integer> map, int[] preorder, int i, int j, int inStart) {
        int n = preorder.length;

        if (i > j || i<0 || j<0 ) // no elements in the left/right subtree
            return null;

        TreeNode root = new TreeNode(preorder[i]);
        int pos = map.get(root.val);
        int leftSizeIn = pos - inStart;

        root.left = solve(map, preorder, i +1, leftSizeIn+i, inStart);
        root.right = solve(map, preorder, leftSizeIn+i+1, j, inStart+leftSizeIn+1);

        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {
        if (preorder.length == 0)
            return null;

        Map<Integer, Integer> map = new HashMap<>();
        int n = preorder.length;

        for (int i = 0; i < n; i++) {
            map.put(inorder[i], i);
        }

        return solve(map, preorder, 0, n-1, 0);
    }
}
