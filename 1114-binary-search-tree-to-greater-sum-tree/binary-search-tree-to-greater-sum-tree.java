
class Solution {
     int sum = 0;
    public TreeNode bstToGst(TreeNode root) {
        

        RevInorder(root);
        return root;
    }
     void RevInorder(TreeNode root){
       
        if(root == null) return;

        RevInorder(root.right);
        sum +=root.val;
        root.val = sum;

        RevInorder(root.left);
    }
}



