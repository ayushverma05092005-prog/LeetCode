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
    HashMap<Long,Integer> map=new HashMap<>();
    long sum=0L;
    int ans=0;
    public void solve(TreeNode root, int  target){
        if(root==null) return ;
        sum+=root.val;
        ans+=map.getOrDefault(sum-target,0);
        map.put((long)sum,map.getOrDefault(sum,0)+1);
        if(root.left!=null) solve(root.left,target);
        if(root.right!=null) solve(root.right,target);
        int freq=map.get(sum);
        if(freq==1) map.remove(sum);
        else map.put((long)sum,map.get(sum)-1);
        sum-=root.val;

    }
    public int pathSum(TreeNode root, int targetSum) {
        map.put(0L,1);
        solve(root,targetSum); 
        return ans;
    }
}