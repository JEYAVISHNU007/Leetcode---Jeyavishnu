// Last updated: 19/12/2026, 21:37:42
class Solution {
    public String rearrangeString(String s, char x, char y) {
        StringBuilder yPart = new StringBuilder();
        StringBuilder midPart = new StringBuilder();
        StringBuilder xPart = new StringBuilder();

        for(char c : s.toCharArray()){
            if(c==y){
                yPart.append(c);
            }else if(c==x){
                xPart.append(c);
            }else{
                midPart.append(c);
            }
        }
        return yPart.toString()+midPart.toString()+xPart.toString();
    }
}