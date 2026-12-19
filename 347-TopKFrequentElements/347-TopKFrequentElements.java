// Last updated: 19/12/2026, 21:41:47
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       HashMap <Integer,Integer> freq=new HashMap<>();
       for(int num:nums){
          freq.put(num,freq.getOrDefault(num,0)+1);
       }
       List<Integer> list=new ArrayList<>(freq.keySet());
       Collections.sort(list,(a,b)->freq.get(b)-freq.get(a));
       int [] result = new int[k];
for(int i=0;i<k;i++){
    result[i]=list.get(i);

    }
    return result;
    }
}


//Time complexity=O(n+mlogm)
//Space complexity=O(m+n)
//<int freq>
//1-3
//2-2
//3-1

