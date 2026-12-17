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
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer>post=new ArrayList<>();
        postOrder(root,post);
        return post;
    }
 int postOrder(TreeNode root,List<Integer>post){
        if(root==null) return 0;
        postOrder(root.left,post);
        postOrder(root.right,post);
        post.add(root.val);
        return 0;
    }
}