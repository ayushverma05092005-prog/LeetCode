/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    TreeNode ans=null;
    public void solve(TreeNode root, TreeNode p, TreeNode q){
        if(root==null) return ;
        if(p.val > root.val && q.val > root.val) solve(root.right,p,q);
        else if(p.val < root.val && q.val < root.val) solve(root.left,p,q);
        else ans=root;
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        solve(root,p,q);
        return ans==null?root:ans;
    }
}