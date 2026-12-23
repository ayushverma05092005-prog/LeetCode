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
    List<String> ans=new ArrayList<>();
    public void solve(TreeNode root,String curr){
        if(root.left==null && root.right==null){
            curr+=root.val;
            ans.add(curr);
            return ;
        }
        if(root.left!=null) solve(root.left,curr+root.val+"->"); 
        if(root.right!=null) solve(root.right,curr+root.val+"->"); 


    }
    public List<String> binaryTreePaths(TreeNode root) {
        solve(root,"");
        return ans;
    }
}