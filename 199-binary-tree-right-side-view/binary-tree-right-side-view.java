
class Solution {
    public List<Integer> rightSideView(TreeNode root) {

        int levels = findLevels(root);
        List<Integer> ans = new ArrayList<>();

        for(int i=0; i<levels; i++){
            ans.add(0);
        }

        getNode(root, 0, ans);
        return ans;
    }

    int findLevels(TreeNode root){
        if(root==null) return 0;
        return 1 + Math.max(findLevels(root.left), findLevels(root.right));
    }

     void getNode(TreeNode root,int lvl, List<Integer> ans){
        if(root==null) return;

        ans.set(lvl, root.val);
        getNode(root.left, lvl+1, ans);
        getNode(root.right, lvl+1, ans);

    }
}