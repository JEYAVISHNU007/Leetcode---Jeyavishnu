// Last updated: 19/12/2026, 21:38:21
class Solution {
    public int sumDistance(int[] nums, String s, int d) {
        int n = nums.length;
        long MOD = 1000000007L;
        long[] pos = new long[n];
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == 'L') {
                pos[i] = (long) nums[i] - d;
            } else {
                pos[i] = (long) nums[i] + d;
            }
        }
        Arrays.sort(pos);
        long prefix = 0;
        long ans = 0;
        for (int i = 0; i < n; i++) {
            ans = (ans + (pos[i] * i - prefix)) % MOD;
            prefix += pos[i];
        }
        return (int) ans;
    }
}