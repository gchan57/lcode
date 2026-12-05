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
    public TreeNode builder(HashMap<Integer,Integer> mapi,int preind[],int[] preorder,int left,int right){
            if(left>right) return null;
           int data=preorder[preind[0]];
           preind[0]++;
           TreeNode root=new TreeNode(data);
           int index=mapi.get(data);
           root.left= builder(mapi,preind, preorder, left,index-1);
           root.right=builder(mapi,preind, preorder, index+1,right);
           return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer,Integer> mapi=new HashMap<>();
        int[] preind=new int[1];
        for(int i=0;i<inorder.length;i++){
            mapi.put(inorder[i],i);
        }
        return builder(mapi,preind, preorder, 0,inorder.length-1);
    }
}