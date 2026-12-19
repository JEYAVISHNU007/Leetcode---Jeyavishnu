// Last updated: 19/12/2026, 21:45:24
class Solution {

    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        solve(nums, 0, new ArrayList<>(), result);
        return result;
    }

    void solve(int[] nums, int index, List<Integer> current, List<List<Integer>> result) {

        if (index == nums.length) {
            result.add(new ArrayList<>(current));
            return;
        }
        current.add(nums[index]);
        solve(nums, index + 1, current, result);
        current.remove(current.size() - 1);
        solve(nums, index + 1, current, result);
    }
}
