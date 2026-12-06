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
    static boolean helper(TreeNode lRoot, TreeNode rRoot){
        if(lRoot == null && rRoot == null){
            return true;
        }
        if(lRoot == null || rRoot == null){
            return false;
        }
        return (lRoot.val == rRoot.val) &&  helper(lRoot.left, rRoot.right) && helper(lRoot.right, rRoot.left);
    }
    public boolean isSymmetric(TreeNode root) {
       if(root == null){
        return true;
       }
       return helper(root.left, root.right);
    }
}