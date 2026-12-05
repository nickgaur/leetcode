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

static int leftSubtreeHeight(TreeNode root) {
        TreeNode curr = root;
        int h = 0;
        while (curr != null) {
            h++;
            curr = curr.left;
        }
        return h;

    }

    static int rightSubtreeHeight(TreeNode root) {
        TreeNode curr = root;
        int h = 0;
        while (curr != null) {
            h++;
            curr = curr.right;
        }
        return h;
    }

    static int helper(TreeNode root, int res) {
        if (root == null) {
            return 0;
        }
        int leftHeight = leftSubtreeHeight(root);
        int rightHeight = rightSubtreeHeight(root);
        if (leftHeight == rightHeight) {
            res = (int) Math.pow(2, leftHeight) - 1;
            return res;

        }
        return 1 + helper(root.left, res) + helper(root.right, res);
    }

    public int countNodes(TreeNode root) {
        // if(root == null){
        //     return 0;
        // }

        // return 1 + countNodes(root.left) + countNodes(root.right);
        return helper(root, 0);
    }
}