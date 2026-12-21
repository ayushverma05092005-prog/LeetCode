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
    public int solve(TreeNode root,boolean il){
        if(root.left==null && root.right==null){
            if(il) return root.val;
            else return 0;
        }
        else if(root.left==null)  return solve(root.right,false);
        else if(root.right==null) return solve(root.left,true);
        return solve(root.left,true)+solve(root.right,false);
    }
    public int sumOfLeftLeaves(TreeNode root) {
       return solve(root,false);
    }
}