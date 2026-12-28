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
    HashMap<Integer,Integer> map=new HashMap<>();
    public TreeNode solve(int[] pre, int prestart, int preend, int[] in, int instart, int inend){
        if(prestart > preend) return null;
        TreeNode root=new TreeNode(pre[prestart]);
        int inroot=map.get(pre[prestart]);
        int inleft=inroot-instart;
        root.left=solve(pre, prestart+1, prestart+inleft, in, instart, inroot-1);
        root.right=solve(pre, prestart+inleft+1, preend, in, inroot+1, inend);
        return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        for(int i=0;i<inorder.length;i++) map.put(inorder[i],i);
        TreeNode root=solve(preorder, 0, preorder.length-1, inorder, 0, inorder.length-1);
        return root;
    }
}