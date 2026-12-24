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
    int ans=0;
    public void solve(TreeNode root,int msf,int csf){
        if(root==null) return ;
        msf=Math.max(msf,root.val);
        csf=Math.min(csf,root.val);
        ans=Math.max(ans,Math.abs(msf-csf));
        if(root.left!=null) solve(root.left, msf,csf);
        if(root.right!=null) solve(root.right, msf,csf);
    }
    public int maxAncestorDiff(TreeNode root) {
        solve(root,root.val,root.val);
        return ans;
    }
}