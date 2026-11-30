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
    public int diameterOfBinaryTree(TreeNode root) {
        int[] maxDiameter = new int[1];
        calculateMaxDiameter(root, maxDiameter);
        return maxDiameter[0];    
    }

    private int calculateMaxDiameter(TreeNode root, int[] maxDiameter) {
        if (root == null) return 0;
        int left = calculateMaxDiameter(root.left, maxDiameter);
        int right = calculateMaxDiameter(root.right, maxDiameter);

        maxDiameter[0] = Math.max(maxDiameter[0], right + left);

        return Math.max(right, left) + 1;
    }
    
}
