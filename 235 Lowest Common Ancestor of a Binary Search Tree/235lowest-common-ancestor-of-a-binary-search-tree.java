// /**
//  * Definition for a binary tree node.
//  * public class TreeNode {
//  *     int val;
//  *     TreeNode left;
//  *     TreeNode right;
//  *     TreeNode(int x) { val = x; }
//  * }
//  */

// class Solution {
//     public void searchPath(TreeNode root, Stack<TreeNode> s, TreeNode key){
//         if(root.val==key.val){
//             s.push(root);
//             return;
//         }
//         s.push(root);
//         if(root.val>key.val){
//             searchPath(root.left, s, key);
//         }
//         else{
//             searchPath(root.right, s, key);
//         }
//     }
//     public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
//         Stack<TreeNode> a = new Stack<>();
//         Stack<TreeNode> b = new Stack<>();

//         searchPath(root, a, p);
//         searchPath(root, b, q);

//         // while(!a.empty() && !b.empty()){
//         //     if(a.peek().val==b.peek().val){
//         //         return a.peek();
//         //     }
//         //     if(a.peek().val<b.peek().val){
//         //         b.pop();
//         //     }
//         //     else{
//         //         a.pop();
//         //     }
//         // }

//         while(a.size() > b.size()){
//             a.pop();
//         }

//         while(b.size() > a.size()){
//             b.pop();
//         }

//         while(!a.isEmpty() && !b.isEmpty()){
//             if(a.peek().val == b.peek().val){
//                 return a.peek();
//             }

//             a.pop();
//             b.pop();
//         }

//         return root;
//     }
// }

// above is my solution

class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        while (root != null) {
            if (p.val < root.val && q.val < root.val) {
                root = root.left;
            }
            else if (p.val > root.val && q.val > root.val) {
                root = root.right;
            }
            else {
                return root;
            }
        }

        return null;
    }
}