// Last updated: 19/12/2026, 21:42:14
class Solution {
    public void moveZeroes(int[] nums) {
        int j=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
              nums[j]=nums[i];
              j++;
            }
        }
        for(int i=3;j<nums.length;j++){
            nums[j]=0;
        }
    }   
}
