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
    // static TreeNode head;

    // static void helper(TreeNode root, TreeNode head) {
    //     if (root == null) {
    //         return;
    //     }
    //     if (root.right != null) {
    //         head.left = new TreeNode(root.right.val);
    //         helper(root.right, head.left);
    //     }
    //     if (root.left != null) {
    //         head.right = new TreeNode(root.left.val);
    //         helper(root.left, head.right);
    //     }
    // }

    public TreeNode invertTree(TreeNode root) {
        // if (root == null) {
        //     return null;
        // }
        // head = new TreeNode(root.val);
        // helper(root, head);
        // return head;

        // ======================
        if(root == null){
            return null;
        }
        TreeNode node = root.left;
        root.left = root.right;
        root.right = node;
        invertTree(root.left);
        invertTree(root.right);

        return root;
    }
}