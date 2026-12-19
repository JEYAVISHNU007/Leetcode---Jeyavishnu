// Last updated: 19/12/2026, 21:46:39
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(res, new ArrayList<>(), candidates, target, 0);
        return res;
    }

    public void backtrack(List<List<Integer>> res, List<Integer> cur, int[] nums, int target, int start) {
        if(target == 0){
            res.add(new ArrayList<>(cur));
            return;
        }
        for(int i = start; i < nums.length; i++){
            if(i > start && nums[i] == nums[i-1]) continue;
            if(nums[i] > target) break;
            cur.add(nums[i]);
            backtrack(res, cur, nums, target - nums[i], i + 1);
            cur.remove(cur.size() - 1);
        }
    }
}