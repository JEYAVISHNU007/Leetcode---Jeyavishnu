// Last updated: 19/12/2026, 21:38:06
class Solution {
    public long largestPerimeter(int[] nums) {
        Arrays.sort(nums);
        long sum=0;
        long ans=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<sum){
                 ans=sum+nums[i];
            }
            sum=sum+nums[i];
        }
         return ans;

    }
}
