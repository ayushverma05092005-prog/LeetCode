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
    public TreeNode solve(int[] nums, int start, int end){
        if(end<start) return null;
        TreeNode root=new TreeNode(nums[(start+end)/2]);
        root.left=solve(nums, start, ((start+end)/2)-1);
        root.right=solve(nums, ((start+end)/2)+1, end);
        return root;
    }
    public TreeNode sortedArrayToBST(int[] nums) {
        return solve(nums, 0, nums.length-1);
    }
}