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
    public boolean solve(TreeNode root, long jyadasejyada, long kmsekm){
        if(root==null) return true;
        boolean kuch=true;
        if(root.val>=jyadasejyada || root.val<=kmsekm) kuch=false;
        if(root.left!=null) {
            if(root.left.val>=root.val ) kuch=false;
            kuch=kuch && solve(root.left,Math.min(jyadasejyada,root.val), kmsekm);
        }
        if(root.right!=null){
             if(root.right.val<=root.val) kuch=false;
             kuch= kuch && solve(root.right,jyadasejyada, Math.max(kmsekm, root.val));
        }
        return kuch;
    }
    public boolean isValidBST(TreeNode root) {
        return solve(root,Long.MAX_VALUE, Long.MIN_VALUE);
    }
}