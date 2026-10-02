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
    static int bstSum(TreeNode root, int sum, int low, int high){
        if(root==null){
            return sum;
        }

        if(root.val>=low && root.val<=high){
            sum+=root.val;
        }

        sum = bstSum(root.left, sum, low, high);
        sum = bstSum(root.right, sum, low, high);

        return sum;
    }

    public int rangeSumBST(TreeNode root, int low, int high) {
        return bstSum(root, 0 ,low, high);
    }
}