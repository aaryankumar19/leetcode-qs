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
    static void findSum(TreeNode root,int targetSum, int sum, List<Integer> path, List<List<Integer>> list){
        if(root==null){
            return;
        }

        path.add(root.val);
        sum+=root.val;

        if(root.left==null && root.right==null){
            if(sum==targetSum){
                list.add(new ArrayList<>(path)); //doing this to insert a copy of list, not the reference
            }
        }

        findSum(root.left, targetSum, sum, path, list);
        findSum(root.right, targetSum, sum, path, list);

        path.remove(path.size()-1);
    }

    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> list = new ArrayList<>();
        List<Integer> path = new ArrayList<>();

        findSum(root, targetSum, 0, path, list);

        return list;
    }
}