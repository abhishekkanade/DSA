
class Solution {

    class Pair{
        int level;
        TreeNode root;
        Pair(int level, TreeNode root){
            this.level = level;
            this.root = root;
        }
    }

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        
        int levels =0;
        levels = findLevels(root);
        for(int i=0; i<levels; i++){
            ans.add( new ArrayList<>() );
        }
        print(root, ans);
        // for(int i=1; i<levels; i++){
            
        // }
        return ans;
    }

    int findLevels(TreeNode root){
        if(root==null) return 0;
        return 1+Math.max(findLevels(root.left),  findLevels(root.right));
    }

    void print(TreeNode root, List<List<Integer>> ans){
        Deque<Pair> que = new ArrayDeque<>();
        if(root!=null) que.add(new Pair(0, root));

        while(!que.isEmpty()){
            Pair pair = que.remove();
            TreeNode node = pair.root;
            int lvl = pair.level;

            ans.get(lvl).add(node.val);

            if(node.left != null) que.add(new Pair(lvl+1, node.left));
            if(node.right != null) que.add(new Pair(lvl+1, node.right));
        }

    }
}