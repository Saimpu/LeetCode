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
 class Pair{
    int index;
    TreeNode node;
    Pair(int index,TreeNode node){
        this.index = index;
        this.node = node;
    }
 }
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        if(root == null){
            return 0;
        }
        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(0,root));
        int max = Integer.MIN_VALUE;
        while(!q.isEmpty()){
            int size = q.size();
                int left = 0;
                int right = 0;
            for(int i = 0;i<size;i++){
                Pair p = q.poll();
                TreeNode node = p.node;
                int in = p.index;
                if(node.left!=null){
                    q.offer(new Pair(2*in+1,node.left));
                }
                if(node.right != null){
                    q.offer(new Pair(2*in+2,node.right));
                }
                if(i==0){
                    left = p.index;
                }
                if(i == size-1){
                    right = p.index;
                }
            }
            max =Math.max(max,right-left+1); 
        }
        return max;
    }
}