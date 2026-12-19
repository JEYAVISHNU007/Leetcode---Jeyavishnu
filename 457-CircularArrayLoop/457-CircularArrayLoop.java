// Last updated: 19/12/2026, 21:40:52
class Solution {
    public boolean circularArrayLoop(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            boolean forward = nums[i] > 0;
            int slow = i;
            int fast = i;
            while (true) {
                slow = next(nums, slow);
                if ((nums[slow] > 0) != forward)
                    break;
                fast = next(nums, fast);
                if ((nums[fast] > 0) != forward)
                    break;
                fast = next(nums, fast);
                if ((nums[fast] > 0) != forward)
                    break;
                if (slow == fast) {
                    if (slow == next(nums, slow))
                        break;

                    return true;
                }
            }
        }
        return false;
    }
    private int next(int[] nums, int i) {
        int n = nums.length;
        return ((i + nums[i]) % n + n) % n;
    }
}