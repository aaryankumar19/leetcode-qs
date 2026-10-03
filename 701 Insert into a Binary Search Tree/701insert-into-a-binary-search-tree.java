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
    public TreeNode insertIntoBST(TreeNode root, int val) {
        // if(root==null){
        //     return new TreeNode(val);
        // }
        // if(val<root.val){
        //     root.left = insertIntoBST(root.left, val);
        // }
        // else{
        //     root.right = insertIntoBST(root.right, val);
        // }
        // return root;

        // gfg says the above approach is naive since it has  o(h) time complexity and o(h) space complexity.
        // let's do it using iteration with o(h) time complexity and o(1) space complexity

        if(root==null){
            return new TreeNode(val);
        }

        TreeNode curr = root;

        while(true){
            if(curr.val>val){
                if(curr.left==null){
                    curr.left=new TreeNode(val);
                    break;
                }
                curr = curr.left;
            }
            else{
                if(curr.right==null){
                    curr.right=new TreeNode(val);
                    break;
                }
                curr = curr.right;
            }
        }

        return root;
    }
}