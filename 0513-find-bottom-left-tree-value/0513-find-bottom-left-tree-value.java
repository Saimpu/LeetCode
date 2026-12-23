class Solution {
    int level=0;
    int val=0;
    public void dfs(TreeNode root,int l){
        if (root==null) return;
        l++;
        if (root.left==null && root.right==null){
            if (l>level){
                level=l;
                val=root.val;
            }
        }
        dfs(root.left,l);
        dfs(root.right,l);
    } 
    public int findBottomLeftValue(TreeNode root) {
        dfs(root,0);
        return val;
    }
}