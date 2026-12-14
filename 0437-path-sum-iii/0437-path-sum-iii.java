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
    int Count(TreeNode root,HashMap<Long,Integer> mapie,int k,long currSum){
        if(root==null) return 0;
        int res=0;
        currSum += root.val;
        if(currSum==k) res++;
        res+=mapie.getOrDefault(currSum-k,0);
        mapie.put(currSum,mapie.getOrDefault(currSum,0)+1);
        res+= Count(root.left,mapie,k,currSum);
        res+= Count(root.right,mapie,k,currSum);
        mapie.put(currSum,mapie.getOrDefault(currSum,0)-1);
        return res; 
    }
    public int pathSum(TreeNode root, int k) {
        HashMap<Long,Integer> mapie=new HashMap<>();
        int c=Count(root,mapie,k,0);
        return c;
    }
}