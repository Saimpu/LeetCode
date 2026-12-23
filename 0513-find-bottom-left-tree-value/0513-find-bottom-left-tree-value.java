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
    public int findBottomLeftValue(TreeNode root) {
        Queue<TreeNode> q = new LinkedList<>();
        List<List<Integer>> li = new ArrayList<>();
        q.offer(root);

        while(!q.isEmpty()){
            int size = q.size();
            List<Integer> sup = new ArrayList<>();
            for(int i = 0;i<size;i++){
                TreeNode node = q.poll();
                sup.add(node.val);
                if(node.left!=null){
                    q.offer(node.left);
                }
                if(node.right != null){
                    q.offer(node.right);
                }
            }
            li.add(sup);
        }
        int ans = li.get(li.size()-1).get(0);
        return ans;
    }
    
}