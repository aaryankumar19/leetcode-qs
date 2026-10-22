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
    public TreeNode balanceBST(TreeNode root) {
        List<Integer> list = new ArrayList<>();

        inOrderTraverse(list, root);
        // System.out.println(list);

        return buildTree(list, 0, list.size()-1);
    }

    public TreeNode buildTree(List<Integer> list, int left, int right){
        if(left>right){
            return null;
        }

        int mid = (left + right)/2;

        TreeNode root = new TreeNode(list.get(mid));

        root.left = buildTree(list, left, mid-1);
        root.right = buildTree(list, mid+1, right);

        return root;
    }

    public void inOrderTraverse(List<Integer> list, TreeNode root){
        if(root==null){
            return;
        }
        inOrderTraverse(list, root.left);
        list.add(root.val);
        inOrderTraverse(list, root.right);
    }
}