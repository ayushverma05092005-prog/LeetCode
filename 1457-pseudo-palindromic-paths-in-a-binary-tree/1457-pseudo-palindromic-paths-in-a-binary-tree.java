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
    public boolean cp(int [] curr ){
        boolean milgya=false;
        for(int i=0;i<curr.length;i++){
            if(curr[i]%2!=0){
                if(milgya) return false;
                milgya=true;
            }
        }
        return true;
    }
    public void solve(TreeNode root,int[] curr){
        if(root.left==null && root.right==null){
            curr[root.val-1]++;
            if(cp(curr)) ans++;
            curr[root.val-1]--;
            return ;
        }
        curr[root.val-1]++;
        if(root.left!=null)solve(root.left,curr);
        if(root.right!=null)solve(root.right,curr);
        curr[root.val-1]--;
    }
    public int pseudoPalindromicPaths (TreeNode root) {
        int[] curr=new int[9];
        solve(root,curr);
        return ans;
    }
}