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
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();
        Queue<TreeNode> q = new ArrayDeque<>();

        if(root==null){
            return list;
        }
        else{
            q.offer(root);
        }

        while(!q.isEmpty()){
            List<Integer> tempList = new ArrayList<>();
            int qLen = q.size();
            for(int i=0;i<qLen;i++){
                TreeNode temp = q.poll();
                if(temp!=null){
                    tempList.add(temp.val);
                }
                if(temp.left!=null){
                    q.offer(temp.left);
                }
                if(temp.right!=null){
                    q.offer(temp.right);
                }
            }
            list.add(tempList);
        }

        return list;
    }
}