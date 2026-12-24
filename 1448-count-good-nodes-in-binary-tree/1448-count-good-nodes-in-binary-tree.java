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
    public void solve(TreeNode root, int msf){
        if(root==null) return ;
        if(msf<=root.val) ans++;
        solve(root.left,Math.max(root.val,msf));
        solve(root.right,Math.max(root.val,msf));

    }
    public int goodNodes(TreeNode root) {
        solve(root,root.val);
        return ans;
    }
}