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
    int curr = 0;
    int curMax = 0;
    int totalMax = 0;
    List<Integer> res = new ArrayList<>();

    public int[] findMode(TreeNode root) {
        inorder(root);
        int[] ans = new int[res.size()];
        for (int i = 0; i < res.size(); i++)
            ans[i] = res.get(i);
        return ans;
    }

    private void inorder(TreeNode root) {
        if (root == null)
            return;

        inorder(root.left);

        if (curr == root.val)
            curMax++;
        else {
            curr = root.val;
            curMax = 1;
        }

        if (totalMax == curMax)
            res.add(root.val);
        else if (totalMax < curMax) {
            totalMax = curMax;
            res.clear();
            res.add(root.val);
        }

        inorder(root.right);

    }
}