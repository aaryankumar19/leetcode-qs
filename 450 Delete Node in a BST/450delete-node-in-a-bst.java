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
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root==null){
            return null;
        }
        if(root.val==key){
            return helper(root);
        }
        TreeNode dummy = root;
        while(root!=null){
            if(key<root.val){
                if(root.left!=null && root.left.val==key){
                    root.left = helper(root.left);
                    break;
                }
                else{
                    root=root.left;
                }
            }
            else{
                if(root.right!=null && root.right.val==key){
                    root.right = helper(root.right);
                    break;
                }
                else{
                    root=root.right;
                }
                }
            }
            return dummy;
        }

    // It takes the key node as input, that means the node that needs to be removed.
    // Then it takes the right subtree and put it in the last right node of the left subtree.
    public TreeNode helper(TreeNode root){
        if(root.right==null){
            return root.left;
        }
        else if(root.left==null){
            return root.right;
        }
        else{
            TreeNode temp = root.right;
            TreeNode lastRight = findLastRight(root.left);
            lastRight.right = temp;
            return root.left;
        }
    }

    public TreeNode findLastRight(TreeNode root){
        while(root.right!=null){
            root = root.right;
        }
        return root;
    }
}