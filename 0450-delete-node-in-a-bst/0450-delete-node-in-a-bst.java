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

 // Help required
class Solution {
    public TreeNode ins(TreeNode root){
        if(root.left==null) return root;
        return ins(root.left);
    }
    public TreeNode solve(TreeNode root, int key){
        if(root==null) return null;
        if(root.val==key){
            if(root.left==null && root.right==null) return null;
            else if(root.right!=null && root.left==null) return root.right;
            else if(root.left!=null && root.right==null) return root.left;
            TreeNode success= ins(root.right);
            root.val=success.val;
            root.right= solve(root.right,success.val);
        }
        if(root.val>key) root.left=solve(root.left, key);
        else root.right=solve(root.right, key);
        return root;
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        return solve(root, key);
    }
}