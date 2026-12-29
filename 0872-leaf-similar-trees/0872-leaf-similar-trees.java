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
    Stack<Integer> st = new Stack<>();

    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        per(root1);
        post(root2);
        return st.isEmpty();
    }

    private void per(TreeNode root) {
        if (root == null)
            return;
        if (root.left == null && root.right == null) {
            st.push(root.val);
            return;
        }
        per(root.left);
        per(root.right);
    }

    private void post(TreeNode root) {
        if (root == null)
            return;
        if (root.left == null && root.right == null) {
            if (st.isEmpty() || root.val != st.peek()) {
                st.push(-1);
            } else {
                st.pop();
            }
            return;
        }

        post(root.right);
        post(root.left);
    }
}