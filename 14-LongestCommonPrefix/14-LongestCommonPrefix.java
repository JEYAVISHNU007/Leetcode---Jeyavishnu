// Last updated: 19/12/2026, 21:47:45
class Solution {
    public String longestCommonPrefix(String[] strs) {
         String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {   
           while (strs[i].indexOf(prefix) != 0) {
               prefix = prefix.substring(0, prefix.length() - 1);
               if (prefix.isEmpty()) {
                   return "";
               }
           }
        }

        return prefix;
}
}
