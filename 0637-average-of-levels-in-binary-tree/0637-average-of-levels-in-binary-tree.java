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
    public List<Double> averageOfLevels(TreeNode root) {
        List<List<Integer>> levels = new ArrayList<>();
        bfs(root,0,levels);
        List<Double> res = new ArrayList<>();
        for(List<Integer> li : levels){
            double avg = 0.0;
            double sum = 0.0;
            for(Integer i:li){
                sum+=i;
            }
            avg = sum/li.size();
            res.add(avg);
        }
        return res;

    }
    public void bfs(TreeNode root , int level , List<List<Integer>> levels){
        if(root == null){
            return;
        }
        if(levels.size() <= level){
            levels.add(new ArrayList<>());
        }
        levels.get(level).add(root.val);
        bfs(root.left,level+1,levels);
        bfs(root.right,level+1,levels);
    }
}