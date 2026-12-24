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
    String ans;
    public String choti(String a, String b){
        for(int i=0;i<Math.min(a.length(),b.length());i++){
            if(a.charAt(i)<b.charAt(i)) return a;
            else if(a.charAt(i)>b.charAt(i)) return b;
        }
        if(a.length()>=b.length()) return b;
        return a;
    }
    public String solve(TreeNode root,String curr){
        if(root==null) return curr;
        if(root.left!=null && root.right!=null){
                String a=solve(root.right,(char)(root.val+97)+curr);
                String b=solve(root.left,(char)(root.val+97)+curr);
                return choti(a,b);
        }
        else if(root.left==null) return solve(root.right,(char)(root.val+97)+curr);
        return solve(root.left,(char)(root.val+97)+curr);

    }
    public String smallestFromLeaf(TreeNode root) {
        return solve(root,"");
    }
}