// Last updated: 19/12/2026, 21:41:29
class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (char val: magazine.toCharArray()) {
            map.put(val, map.getOrDefault(val, 0) + 1);
        }
        for (char val : ransomNote.toCharArray()) { 
            if (!map.containsKey(val) || map.get(val) == 0) { 
                return false;
            }
            map.put(val, map.get(val) - 1);
        }
        return true;
}
}