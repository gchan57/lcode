
class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res=new ArrayList<>();
        TreeNode curr=root;
        while(curr!=null){
            if(curr.left==null){
                res.add(curr.val);
                curr=curr.right;
            }
            else{
                TreeNode precd=curr.left;
                while(precd.right!=null && precd.right!=curr){
                    precd=precd.right;
                }
                if(precd.right==null){
                    precd.right=curr;
                    curr=curr.left;
                }
                else{
                    res.add(curr.val);
                    curr=curr.right;
                    precd.right=null;
                }
            }
        }
        return res;
    }
}