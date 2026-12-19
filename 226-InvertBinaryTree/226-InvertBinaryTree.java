// Last updated: 19/12/2026, 21:42:41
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
    public TreeNode invertTree(TreeNode root) {
        if(root == null){  //Base class
            return null;
        }
        TreeNode temp=root.left; //swap left and right children
        root.left=root.right;
        root.right=temp;
        
        invertTree(root.left);
        invertTree(root.right);
    
    return root;
}
}
