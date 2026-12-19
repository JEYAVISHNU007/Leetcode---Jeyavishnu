// Last updated: 19/12/2026, 21:47:05
class Solution {
    public int removeElement(int[] nums, int val) {
    if(nums.length==0){
        return 0;
    }
    int i=0;
    for(int j=0;j<nums.length;j++){
        if(nums[j]!=val){
        nums[i]= nums[j];
        i++;   
        }
    }
    return i;
    }
}

      