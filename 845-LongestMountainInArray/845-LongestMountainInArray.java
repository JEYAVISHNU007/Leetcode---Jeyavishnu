// Last updated: 19/12/2026, 21:39:34
class Solution {
    public int longestMountain(int[] arr) {
        if(arr.length<3) return 0;
        int n=arr.length;
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            int c1=0,c2=0,a=i,b=i;
            while(a>0){
                if(arr[a - 1] < arr[a]) c1++;
                else break;
                a--;
            }
            while(b<n-1){
                if((arr[b] > arr[b + 1])) c2++;
                else break;
                b++;
            }
            if(c1==0 || c2==0) ans[i]=0;
            else ans[i]=c1+c2+1;
        }
        Arrays.sort(ans);
        return ans[n-1];
    }
}
