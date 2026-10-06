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
    public boolean isValid(TreeNode key, long left, long right){
        if(key==null){
            return true;
        }

        if(key.val<=left || key.val>=right){
            return false;
        }

        return (isValid(key.left, left, key.val) && isValid(key.right, key.val, right));
    }
    public boolean isValidBST(TreeNode root) {
        // there is a testcase where the val of the node is 2^31-1.
        // This is fucking up the code submission, use long instead
        // why handle this edge case seperately while u can use long
        return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
}