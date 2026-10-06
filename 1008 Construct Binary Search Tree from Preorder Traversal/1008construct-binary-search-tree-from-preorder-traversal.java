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
    public void addNode(TreeNode root, int key){
        TreeNode curr = root;
        while(true){
            if(curr.left!=null && curr.val>key){
                curr=curr.left;
            }
            else if(curr.right!=null && curr.val<key){
                curr=curr.right;
            }
            if(curr.left==null && curr.val>key){
                curr.left = new TreeNode(key);
                break;
            }
            if(curr.right==null && curr.val<key){
                curr.right = new TreeNode(key);
                break;
            }
        }
    }

    public TreeNode bstFromPreorder(int[] preorder) {
        TreeNode root = new TreeNode(preorder[0]);

        for(int i=1;i<preorder.length;i++){
            addNode(root, preorder[i]);
        }

        return root;
    }
}