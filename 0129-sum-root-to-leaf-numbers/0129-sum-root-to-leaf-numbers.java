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
    static int finalRes = 0;

    static void helper(TreeNode root, int res) {
        if (root.left == null && root.right == null) {
            finalRes += ((res * 10 ) + root.val);
            return;
        }
        if (root.left != null) {
            helper(root.left, (res * 10) + root.val);

        }
        if (root.right != null) {
            helper(root.right, (res * 10) + root.val);
        }
    }

    public int sumNumbers(TreeNode root) {
        finalRes = 0;
        helper(root, 0);
        return finalRes;

    }
}