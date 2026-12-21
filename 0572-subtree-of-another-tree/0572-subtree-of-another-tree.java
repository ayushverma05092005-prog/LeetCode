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
    public boolean helper(TreeNode root, TreeNode sr){
        if(root==null && sr==null) return true;
        if(root==null || sr==null) return false;
        if(root.val!=sr.val) return false;
        return helper(root.left,sr.left) && helper(root.right,sr.right); 
    }
    public boolean solve(TreeNode root, TreeNode sr){
        if(root==null) return false;
        boolean myself=helper(root,sr);
        if(myself) return true;
        return solve(root.right,sr) || solve(root.left,sr);
    }
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        return solve(root,subRoot);
    }
}