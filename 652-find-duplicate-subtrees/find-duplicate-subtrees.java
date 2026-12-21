class Solution {
    public String dfs(TreeNode root, HashMap<String,Integer> map,ArrayList<TreeNode> res){
        if(root==null) return "NULL";
        String s = root.val + "," + dfs(root.left,map,res) + "," + dfs(root.right,map,res);
        if(map.getOrDefault(s,0)==1) res.add(root);
        map.put(s,map.getOrDefault(s,0)+1);
        return s;
    }
    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {
        HashMap<String,Integer> map = new HashMap<>();
        ArrayList<TreeNode> res = new ArrayList<>();
        dfs(root,map,res);
        return res;
    }
}