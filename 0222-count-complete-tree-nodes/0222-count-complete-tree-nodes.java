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
    public int cl(TreeNode root){
        if(root==null) return 0;
        return 1+cl(root.left);
    }
    public int cr(TreeNode root){
        if(root==null) return 0;
        return 1+cr(root.right);
    }
    public int solve(TreeNode root){
        if(root==null) return 0;
        int l=cl(root);
        int r=cr(root);
        if(l==r) return (1<<r)-1;
        return 1+solve(root.left)+solve(root.right);
    }
    public int countNodes(TreeNode root) {
        return solve(root);
    }
}