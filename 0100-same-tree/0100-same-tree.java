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
    public boolean preOrder(TreeNode p ,TreeNode q){
        if(p==null && q==null) return true;
        if(p==null || q==null) return false;

        if(p.val!=q.val){
            return false;
        }
       boolean left= preOrder(p.left,q.left);
       boolean right= preOrder(p.right,q.right);
       return left && right;

    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
     /*if(p==null && q!=null )return false;
     if(p!=null && q==null) return false;*/
     return preOrder(p,q);

    }
}