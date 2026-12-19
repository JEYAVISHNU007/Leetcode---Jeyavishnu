// Last updated: 19/12/2026, 21:41:05
class Solution {
    public int countSegments(String s) {
        s = s.trim();
        if (s.length() == 0)
            return 0;
        return s.split("\\s+").length;
    }
}