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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        int levels =0;
        levels = findLevels(root);
        for(int i=0; i<levels; i++){
            ans.add( print(root, 0, i, new ArrayList<>()) );
        }
        return ans;
    }

    int findLevels(TreeNode root){
        if(root==null) return 0;
        return 1+Math.max(findLevels(root.left),  findLevels(root.right));
    }

    List<Integer> print(TreeNode root, int level, int curr, List<Integer> list){
        if(root==null) return list;

        if(curr==level){
            list.add(root.val);
            return list;
        }

        print(root.left, level+1, curr, list);
        print(root.right, level+1, curr, list);

        return list;
    }
}