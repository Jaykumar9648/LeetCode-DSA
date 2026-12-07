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
    public TreeNode buildTree(int[] inorder, int[] postorder) {
     int n=postorder.length;
     return build(0, n-1, 0, n-1, postorder, inorder);
    }

     public TreeNode build(int polo, int poeh, int inlo, int inh, int postorder[], int inorder[]){
        if(polo>poeh || inlo>inh){
            return null;
        }
        int val=postorder[poeh];
        TreeNode root=new TreeNode(val);
        int r=0;
        for(int i=inlo; i<=inh; i++){
            if(inorder[i]==val){
                r=i;
                break;

            }
        }
        int cnt=r-inlo;
       root.left = build(polo, polo + cnt - 1,inlo, r - 1,postorder, inorder);
            root.right = build( polo + cnt, poeh - 1,
        r + 1, inh,
        postorder, inorder
    );
         return root;
     }
    
}