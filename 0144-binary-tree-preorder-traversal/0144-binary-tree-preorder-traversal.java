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
    public List<Integer> preorderTraversal(TreeNode root) {

        List<Integer> result = new ArrayList<>();

        // Start preorder traversal
        preorder(root, result);

        return result;
    }

    public void preorder(TreeNode root, List<Integer> result) {

        // Base case: If node is null, stop
        if (root == null) {
            return;
        }

        // Step 1: Visit Root (add current node)
        result.add(root.val);

        // Step 2: Traverse Left subtree
        preorder(root.left, result);

        // Step 3: Traverse Right subtree
        preorder(root.right, result);
    }
}