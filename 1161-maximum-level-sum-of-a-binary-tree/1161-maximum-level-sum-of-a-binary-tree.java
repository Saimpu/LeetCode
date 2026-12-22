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
        if(root == null){
            return 0;
        }
        Queue<TreeNode> q = new ArrayDeque<>();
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
            // System.out.println(sum);
            if(max < sum){
                max = sum;
                c = level;
            }
            System.out.println(max);
        }
        return c;
    }
}