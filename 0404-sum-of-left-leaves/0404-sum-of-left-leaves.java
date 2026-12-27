class Solution {
    int c = 0;

    public int sumOfLeftLeaves(TreeNode root) {
        c = 0;
        traverse(root);
        return c;
    }

    void traverse(TreeNode root) {
        if (root == null) {
            return;
        }

        if (root.left != null &&
            root.left.left == null &&
            root.left.right == null) {

            c += root.left.val;
        }

        traverse(root.left);
        traverse(root.right);
    }
}