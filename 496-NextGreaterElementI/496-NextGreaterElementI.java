// Last updated: 19/12/2026, 21:40:47
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] ans=new int[nums1.length];
        Stack<Integer> stack = new Stack<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int x:nums2){
            while(!stack.isEmpty() && x >stack.peek()){
                map.put(stack.pop(),x);
            }
            stack.push(x);
        }
        while(!stack.isEmpty()){
            map.put(stack.pop(),-1);
        }
        for(int i=0;i<nums1.length;i++){
            ans[i]=map.get(nums1[i]);
        }
        return ans;
    
    }
    
}