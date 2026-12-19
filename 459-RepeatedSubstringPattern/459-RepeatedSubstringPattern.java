// Last updated: 19/12/2026, 21:40:49
class Solution {
    public boolean repeatedSubstringPattern(String s) {
        int n = s.length();
        for (int len = 1; len <= n / 2; len++) {
            if (n % len == 0) {
                String part = s.substring(0, len);
                StringBuilder sb = new StringBuilder();
                while (sb.length() < n) {
                    sb.append(part);
                }
                if (sb.toString().equals(s)) {
                    return true;
                }
            }
        }
        return false;
    }
}