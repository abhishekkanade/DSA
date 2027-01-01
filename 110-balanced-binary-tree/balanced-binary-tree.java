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
    public boolean isBalanced(TreeNode root) {
        return check(root);
    }

    boolean check(TreeNode root){
        if(root==null) return true;

        int left = count(root.left);
        int right = count(root.right);
        if(left-right>1 || left-right < -1) return false;
        return (check(root.left) && check(root.right));

    }

    int count(TreeNode root){
        if(root==null) return 0;
        return 1+Math.max(count(root.left), count(root.right));
    }
}