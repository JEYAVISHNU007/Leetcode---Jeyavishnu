// Last updated: 19/12/2026, 21:42:51
class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {

            if (set.contains(num)) {     // If element already exists, duplicate found
                return true;
            }
            set.add(num);   // Add element to set
        }

        // No duplicates found
        return false;
    }
}