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
    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        int n=preorder.length;
        return solve(0, n-1, 0, preorder, postorder);
    }
    public TreeNode solve(int prestart, int preend, int poststart , int[] preorder, int[] postorder){
        if(prestart>preend){
             return null;
        }
       
        TreeNode root=new TreeNode(preorder[prestart]);
         if(prestart==preend){
            return root;
        }
         int nextNode=preorder[prestart+1];
         int i=poststart;
         while(postorder[i]!=nextNode){
                 i++;
         }
         int num=i-poststart+1;
         root.left=solve(prestart+1, prestart+num, poststart, preorder , postorder);
         root.right=solve(prestart+num+1, preend, i+1, preorder , postorder); 
         return root; 
    }
}