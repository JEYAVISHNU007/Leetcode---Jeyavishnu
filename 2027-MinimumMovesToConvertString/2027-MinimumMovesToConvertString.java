// Last updated: 19/12/2026, 21:38:25
class Solution {
    public int minimumMoves(String s) {
        int moves=0;
        int i=0;
        while(i<s.length()){
            if(s.charAt(i)=='X'){
                moves++;
                i+=3;
            }else{
                i++;
            }
        }
        return moves;
    }
}