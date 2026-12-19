// Last updated: 19/12/2026, 21:38:19
class Solution {
    public int maximumSetSize(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int limit = n / 2;
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        for (int x : nums1)
            set1.add(x);
        for (int x : nums2)
            set2.add(x);
        int common = 0;
        for (int x : set1) {
            if (set2.contains(x))
                common++;
        } 
        int take1 = Math.min(set1.size(), limit);
        int take2 = Math.min(set2.size(), limit);
        int union = set1.size() + set2.size() - common;
        return Math.min(union, take1 + take2);
    }
}