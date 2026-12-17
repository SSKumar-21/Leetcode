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
    public boolean findTarget(TreeNode root, int k) {
        return key(root,root,k);
    }

    private boolean key(TreeNode root,TreeNode ori,int k){
        if (root == null) return false;
        int key = k - root.val;
        if (key != root.val && search(ori,key )) return true;
        return key(root.left,ori, k) || key(root.right,ori, k);
    }

    private boolean search(TreeNode root,int key){
        if (root == null) return false;
        
        if(root.val == key) return true;
        
        if(root.val < key) return search(root.right,key);
        else return search(root.left,key);
    }
}