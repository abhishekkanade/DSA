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

    static boolean flag;

    public boolean hasPathSum(TreeNode root, int targetSum) {
        int sum=0;
        flag=false;
        find(root, sum, targetSum);
        System.out.print(sum);
        return flag;
    }

    void find(TreeNode root, int sum, int targetSum){
        if(root==null) return;

        find(root.left, sum+root.val, targetSum);
        find(root.right, sum+root.val, targetSum);

        if((root.left==null && root.right==null) && ((sum+root.val)==targetSum)) flag=true; 
        
    }

}