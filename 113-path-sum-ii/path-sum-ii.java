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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
        traverse(root, new ArrayList<Integer>(), ans, targetSum);
        return ans;
        
    }

    void traverse(TreeNode root, List<Integer> list, List<List<Integer>> ans, int sumLeft){
        if(root==null) return;

        list.add(root.val);
        sumLeft -= root.val;

        if((root.left==null && root.right==null) && (sumLeft==0)) ans.add(list); 

        ArrayList<Integer> list1 = new ArrayList<>(list);
        ArrayList<Integer> list2 = new ArrayList<>(list);

        traverse(root.left, list1, ans, sumLeft);
        traverse(root.right, list2, ans, sumLeft);

    }
}