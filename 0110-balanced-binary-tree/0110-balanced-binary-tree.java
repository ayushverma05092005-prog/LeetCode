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
    boolean ans=true;
    public int solve(TreeNode root){
        if(root==null) return 0;
        int ld=1+solve(root.left);
        int rd=1+solve(root.right);
        if(Math.abs(ld-rd)>1) ans=false;
        return Math.max(ld,rd);
    }
    public boolean isBalanced(TreeNode root) {
        int md=solve(root);
        return ans;
    }
}