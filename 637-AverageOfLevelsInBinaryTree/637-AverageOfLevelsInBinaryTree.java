// Last updated: 19/12/2026, 21:40:21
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
    List<Double> sum = new ArrayList<>();
    List<Integer> count = new ArrayList<>();

    public List<Double> averageOfLevels(TreeNode root) {
        dfs(root, 0);

        List<Double> result = new ArrayList<>();

        for (int i = 0; i < sum.size(); i++) {
            result.add(sum.get(i) / count.get(i));
        }
        return result;
    }
    public void dfs(TreeNode root, int level) {
        if (root == null) {
            return;
        }
        if (level == sum.size()) {
            sum.add((double) root.val);
            count.add(1);
        } else {
            sum.set(level, sum.get(level) + root.val);
            count.set(level, count.get(level) + 1);
        }
        dfs(root.left, level + 1);
        dfs(root.right, level + 1);
    }
}
                   