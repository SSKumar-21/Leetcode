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
    int res = 0;
    public int longestZigZag(TreeNode root) {
        zig(root, 0, 0);
        return res;
    }

    private void zig(TreeNode root, int l,int r){
        if (root == null) return;

        res = Math.max(res, Math.max(l, r));

        zig(root.left, r + 1,0);
        zig(root.right, 0,l + 1);

    }
}