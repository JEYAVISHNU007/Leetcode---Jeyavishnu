// Last updated: 19/12/2026, 21:39:17
class Solution {
    public int fib(int n) {
        if (n<=1) return n;
        return fib(n-1) + fib(n-2);
    }
}