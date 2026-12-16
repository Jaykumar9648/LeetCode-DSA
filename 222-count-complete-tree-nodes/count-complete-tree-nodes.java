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
    public int getleft(TreeNode root){
         TreeNode temp=root;
         int l=0;
         while(temp!=null){
             l++;
             temp=temp.left;
         }
         return l;
    }
    public int getright(TreeNode root){
         TreeNode temp=root;
         int r=0;
         while(temp!=null){
             r++;
             temp=temp.right;
         }
         return r;
    }
    public int countNodes(TreeNode root) {
            if (root == null) return 0;
            int l=getleft(root);
            int r=getright(root);

        if(l==r){
            return (int)(Math.pow(2, l) - 1);
        }
        return countNodes(root.left)+countNodes(root.right)+1;
    }
}