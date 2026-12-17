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
 import java.util.*;
class Solution {
    static HashMap<Integer,Integer> hm=new HashMap();
    static int[] in,post;
    static int postIdx=-1;
    public static TreeNode buildTree(int start,int end){
        if(start>end) return null;
        int value=post[postIdx--];
        TreeNode root=new TreeNode(value);
        int rootIdx=hm.get(value);
        root.right=buildTree(rootIdx+1,end);
        root.left=buildTree(start,rootIdx-1);
        return root;
    }
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        hm.clear();
        in=inorder;
        post=postorder;
        postIdx=inorder.length-1;
        for(int i=0;i<inorder.length;i++){
            hm.put(inorder[i],i);
        }
        return buildTree(0,inorder.length-1);
    }
}