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
    public int maxLevelSum(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        int max = Integer.MIN_VALUE;
        int c = 0;
        int level = 0;
        q.offer(root);
        while(!q.isEmpty()){
            int size = q.size();
            int sum = 0;
            level++;
            for(int i = 0;i<size;i++){
                TreeNode node = q.poll();
                sum += node.val;
                if(node.left!=null){
                    q.offer(node.left);
                }
                if(node.right != null){
                    q.offer(node.right);
                }
            }
            if(max < sum){
                max = sum;
                c = level;
            }
        }
        return c;
    }
}