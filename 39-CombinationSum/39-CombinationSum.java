// Last updated: 19/12/2026, 21:46:41
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> cur = new ArrayList<>();
        make(res,cur,0,candidates,target);
        return res;
    }
    public void make(List<List<Integer>> res,List<Integer> cur,int index,int[] arr,int k){
        if(k == 0){
            res.add(new ArrayList<>(cur));
            return;
        }
        if(k<0 || index >= arr.length){
            return;
        }
        
        cur.add(arr[index]);
        make(res,cur,index,arr,k-arr[index]);


        cur.remove(cur.size() - 1);
        make(res,cur,index+1,arr,k);
    }
}







