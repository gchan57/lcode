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
    int rec(int[] res,TreeNode root){
        if(root==null) return 0;
        int l=Math.max(0,rec(res,root.left));
        int r=Math.max(0,rec(res,root.right));
        int sum=root.val+l+r;
        res[0] = Math.max(res[0],sum);
        return root.val+Math.max(l,r);
    }
    public int maxPathSum(TreeNode root) {
        int res[] = {root.val};
        rec(res,root);
        return res[0];
    }
}