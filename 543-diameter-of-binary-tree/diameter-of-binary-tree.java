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

    static int ans;

    public int diameterOfBinaryTree(TreeNode root) {

// BRUTE FORCE APPROACH - T.C. = O(n2)
        // if(root==null) return 0;
        // int rootdiameter = level(root.left)+level(root.right);
        // int leftdiameter = diameterOfBinaryTree(root.left);
        // int rightdiameter = diameterOfBinaryTree(root.right);
        // return Math.max(rootdiameter, Math.max(leftdiameter, rightdiameter));
        ans=0;
        level(root);
        return ans;
    }

    int level(TreeNode root){
        // if(root==null) return 0;
        // return 1+Math.max(level(root.left), level(root.right));
        
        if(root==null) return 0;
        int left = level(root.left);
        int right = level(root.right);
        if(left+right > ans) ans = left+right;
        return 1+Math.max(left, right);
    }
}