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
    boolean isBalanced = true;
    public boolean isBalanced(TreeNode root) {
            return maxHeightApproach2(root) != -1;
        }
        
        private int maxHeightApproach2(TreeNode root){
            if(root == null) return 0;
            
            int left = maxHeightApproach2(root.left);
            if(left == -1) return -1;
            
            int right = maxHeightApproach2(root.right);
            if(right == -1) return -1;
            
            if(Math.abs(right-left) > 1) return -1;
            
            return (1 + Math.max(left, right));
        }
}
