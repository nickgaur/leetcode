/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {

    // static boolean findAncestors(TreeNode root, int search, ArrayList<TreeNode> list) {
    //     if (root == null) {
    //         return false;
    //     }
    //     if (root.val == search) {
    //         list.add(root);
    //         return true;
    //     }
    //     if (findAncestors(root.left, search, list)) {
    //         list.add(root);
    //         return true;
    //     }
    //     if (findAncestors(root.right, search, list)) {
    //         list.add(root);
    //         return true;
    //     }
    //     return false;
    // }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode first, TreeNode second) {
        // NAIVE APPROACH
        // if(root == null){
        //     return null;
        // }
        // ArrayList<TreeNode> list1 = new ArrayList<>();
        // ArrayList<TreeNode> list2 = new ArrayList<>();
        // findAncestors(root, first.val, list1);
        // findAncestors(root, second.val, list2);
        // for (TreeNode node1 : list1) {
        //     for (TreeNode node2 : list2) {
        //         if (node1 == node2) {
        //             return node1;
        //         }
        //     }
        // }
        // return null;
        if(root == null){
            return null;
        }
        if(root.val == first.val || root.val == second.val){
            return root;
        }
        TreeNode leftLCA = lowestCommonAncestor(root.left, first, second);
        TreeNode rightLCA = lowestCommonAncestor(root.right, first, second);
        if(leftLCA != null && rightLCA != null){
            return root;
        }
        else if(leftLCA != null){
            return leftLCA;
        }
        else{
            return rightLCA;
        }

    }
}