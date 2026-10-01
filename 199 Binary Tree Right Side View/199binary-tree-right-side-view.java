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
    public List<Integer> rightSideView(TreeNode root) {
        Queue<TreeNode> q = new ArrayDeque<>();
        List<Integer> list = new ArrayList<>();
        if(root==null){
            return list;
        }
        q.offer(root);

        while(!q.isEmpty()){
            int len = q.size();
            for(int i=0;i<len;i++){
                TreeNode first = q.peek();
                if(first.left!=null){
                    q.offer(first.left);
                }
                if(first.right!=null){
                    q.offer(first.right);
                }
                if(i==len-1){
                    list.add(q.peek().val);
                }
                q.poll();
            }
        }

        return list;
    }
}