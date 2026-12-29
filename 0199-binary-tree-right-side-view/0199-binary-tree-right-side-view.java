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
    List<Integer> res = new ArrayList<>();
    int depth = 1;

    public List<Integer> rightSideView(TreeNode root) {
        res.clear();
        view(root, 1);
        return res;
    }

    private void view(TreeNode root,int d){
        if(root == null) return;
        
        if (d == depth) {
            res.add(root.val);
            depth++;
        }
        view(root.right, d + 1);
        view(root.left, d + 1);
    }
}