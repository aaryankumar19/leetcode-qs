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
    static void traverse(TreeNode root, List<Integer> list, int num){
        if(root==null){
            return;
        }
        num = num*10 + root.val;

        if(root.left==null && root.right==null){
            list.add(num);
        }

        traverse(root.left, list, num);
        traverse(root.right, list, num);
    }

    public int sumNumbers(TreeNode root) {
        List<Integer> list = new ArrayList<>();

        traverse(root, list, 0);

        int res=0;
        for(int i: list){
            res=res+i;
        }

        return res;
    }
}