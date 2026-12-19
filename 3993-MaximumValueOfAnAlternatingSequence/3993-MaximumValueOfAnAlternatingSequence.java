// Last updated: 19/12/2026, 21:37:46
class Solution {
    public long maximumValue(int n, int s, int m) {
        if(n==1){
            return s;
        }
        long k=n/2;
        return (long)s+(k*m)-(k-1);
    }
}