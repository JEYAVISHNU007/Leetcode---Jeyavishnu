// Last updated: 19/12/2026, 21:42:32
class Solution {
    public boolean isPowerOfTwo(int n) {
        return n>0 && (n & (n-1)) == 0;
    }
}