/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
public class Codec {

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();

        if(root == null) {
            return "";
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while(!q.isEmpty()) {
            root = q.poll();
            if(root == null) {
                sb.append("n ");
                continue;
            }
            q.offer(root.left);
            q.offer(root.right);
            sb.append(root.val + " ");
        }

        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        if(data.isEmpty()) 
            return null;

        String[] nodes = data.split(" ");
        TreeNode root = new TreeNode(Integer.parseInt(nodes[0]));

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        int i = 1;

        while(!q.isEmpty()) {
            TreeNode parent = q.poll();

            String left = nodes[i++];
            if(!left.equals("n")) {
                parent.left = new TreeNode(Integer.parseInt(left));
                q.offer(parent.left);
            }

            String right = nodes[i++];
            if(!right.equals("n")) {
                parent.right = new TreeNode(Integer.parseInt(right));
                q.offer(parent.right);
            }
        }

        return root;
    }
}

// Your Codec object will be instantiated and called as such:
// Codec ser = new Codec();
// Codec deser = new Codec();
// TreeNode ans = deser.deserialize(ser.serialize(root));
