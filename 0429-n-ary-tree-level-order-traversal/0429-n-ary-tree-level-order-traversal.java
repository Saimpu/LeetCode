/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

class Solution {
    public List<List<Integer>> levelOrder(Node root) {
        if(root == null){
            return new ArrayList<>();
        }
        List<List<Integer>> levels = new ArrayList<>();
        Queue<Node> q = new ArrayDeque<>();
        q.offer(root);
        while(!q.isEmpty()){
            int size = q.size();
            List<Integer> li = new ArrayList<>();
            for(int i = 0;i<size;i++){
                Node node = q.poll();
                List<Node> child = node.children;
                for(Node node1 : child){
                    q.offer(node1);
                }
                li.add(node.val);
            }
            levels.add(li);
        }
        return levels;
    }
    
}