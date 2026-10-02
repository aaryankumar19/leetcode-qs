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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        Deque<TreeNode> q = new ArrayDeque<>();
        List<List<Integer>> list = new ArrayList<>();
        if(root==null){
            return list;
        }
        q.offer(root);
        boolean reverse = false;

        while(!q.isEmpty()){
            List<Integer> tempList = new ArrayList<>();
            int len = q.size();
            for(int i=0; i<len; i++){
                TreeNode temp = q.peek();
                if(temp.left!=null){
                    q.offer(temp.left);
                }
                if(temp.right!=null){
                    q.offer(temp.right);
                }
                tempList.add(temp.val);
                q.poll();
            }
            if(reverse){
                Collections.reverse(tempList);
                list.add(tempList);
                reverse=false;
            }
            else{
                list.add(tempList);
                reverse=true;
            }
        }

        return list;
    }
}