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

    public int pathSum(TreeNode root, int targetSum) {
        if (root == null) return 0;

        check(root, targetSum);

        pathSum(root.left, targetSum);
        pathSum(root.right, targetSum);

        return res;
    }

    private void check(TreeNode root, long targetSum) {
        if (root == null) return;

        targetSum -= root.val;

        if (targetSum == 0) res++;

        check(root.left, targetSum);
        check(root.right, targetSum);
    }
}