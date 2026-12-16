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
    // static int findMin(TreeNode root) {
    //     if (root == null) {
    //         return Integer.MAX_VALUE;
    //     }
    //     int leftVal = findMin(root.left);
    //     int rightVal = findMin(root.right);
    //     return Math.min(root.val, Math.min(leftVal, rightVal));
    // }

    // static int findMax(TreeNode root) {
    //     if (root == null) {
    //         return Integer.MIN_VALUE;
    //     }
    //     int leftVal = findMax(root.left);
    //     int rightVal = findMax(root.right);
    //     return Math.max(root.val,Math.max(leftVal, rightVal));
    // }

    static void helper(TreeNode root, ArrayList<Integer> list){
        if(root == null){
            return;
        }
        helper(root.left, list);
        list.add(root.val);
        helper(root.right, list);
    }

    public boolean isValidBST(TreeNode root) {
        // if (root == null) {
        //     return true;
        // }
        // int leftMax = findMax(root.left);
        // int rightMin = findMin(root.right);

        // if(leftMax == Integer.MIN_VALUE && rightMin == Integer.MAX_VALUE){
        //     return true;
        // }
        // if (leftMax >= root.val || rightMin <= root.val) {
        //     return false;
        // }
        // return isValidBST(root.left) && isValidBST(root.right);
        ArrayList<Integer> list = new ArrayList<>();
        helper(root, list);
        for(int i = 0 ;i  < list.size() - 1; i++){
            if(list.get(i) >= list.get(i + 1)){
                return false;
            }
        }
        return true;
    }
}