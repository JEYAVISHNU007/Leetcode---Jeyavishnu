// Last updated: 19/12/2026, 21:44:39
class Solution {
    int preIndex = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return helper(preorder, inorder, 0, inorder.length - 1);
    }
    private TreeNode helper(int[] preorder, int[] inorder, int left, int right) {
        if (left > right)
            return null;
        int rootValue = preorder[preIndex++];
        TreeNode root = new TreeNode(rootValue);
        int index = left;
        while (inorder[index] != rootValue)
            index++;
        root.left = helper(preorder, inorder, left, index - 1);
        root.right = helper(preorder, inorder, index + 1, right);
        return root;
    }
}