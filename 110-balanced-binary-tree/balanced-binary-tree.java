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

    static boolean ans;

    public boolean isBalanced(TreeNode root) {
        //return check(root);  brute-force

        ans=true;
        count(root);
        return ans;
    }

// T.C. = O(n2) not good
    // boolean check(TreeNode root){
    //     if(root==null) return true;

    //     int left = count(root.left);
    //     int right = count(root.right);
    //     if(Math.abs(left-right) > 1) return false;
    //     return (check(root.left) && check(root.right));

    // }

    int count(TreeNode root){
// T.C. = O(n2)
        // if(root==null) return 0;
        // return 1+Math.max(count(root.left), count(root.right));

        if(root==null) return 0;
        int leftsize = count(root.left);
        int rightsize = count(root.right);
        if(Math.abs(leftsize-rightsize)>1) ans=false;

        return 1+Math.max(leftsize, rightsize);
    }
}