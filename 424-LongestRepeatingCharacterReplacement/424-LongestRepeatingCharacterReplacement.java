// Last updated: 19/12/2026, 21:41:07
class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int[] freq = new int[26];
        int maxF=0;
        int maxL=0;
        int winL=0;
        int n = s.length();
        for(int right=0;right<n;right++){
            char ch = s.charAt(right);
            freq[ch-'A']++;
            maxF = Math.max(maxF,freq[ch-'A']);
            winL = right - left + 1;
            if(winL - maxF > k){
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            maxL = Math.max(maxL,right - left +1);
        }
        return maxL;
    }
}