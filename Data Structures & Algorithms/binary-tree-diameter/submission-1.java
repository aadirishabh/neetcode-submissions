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
    private int diameter;
        public int diameterOfBinaryTree(TreeNode root) {

            diameter = 0;
            maxDepthWithDiameterUpdate(root);
            return diameter;
        }
        
        private int maxDepthWithDiameterUpdate(TreeNode root){
            if(root == null) return 0;
            int left = maxDepthWithDiameterUpdate(root.left);
            int right = maxDepthWithDiameterUpdate(root.right);
            
            diameter = Math.max(diameter, left + right);
            return 1 + Math.max(left, right);
        }
}
