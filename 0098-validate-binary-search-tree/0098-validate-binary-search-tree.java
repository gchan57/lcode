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
    public boolean isValidBST(TreeNode root) {
        TreeNode curr=root;
        long older=Long.MIN_VALUE;
        long newer=0;
        while(curr!=null){
            if(curr.left==null){
                newer=curr.val;
                if(newer<=older) return false;
                older=newer;
                curr=curr.right;
            }
            else{
                TreeNode prev=curr.left;
                while(prev.right!=null&&prev.right!=curr){
                    prev=prev.right;
                }
                if(prev.right==null){
                    prev.right=curr;
                    curr=curr.left;
                }
                else{
                newer=curr.val;
                if(newer<=older) return false;
                older=newer;
                prev.right=null;
                curr=curr.right;
                }
            }
        }
        return true;
    }
}