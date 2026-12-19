// Last updated: 19/12/2026, 21:46:45
class Solution {
    public String countAndSay(int n) {
        String curr="1";
        for(int k=1;k<n;k++){
            String next= "";
            int i=0;
            while(i<curr.length()){
                int currcharcount =1;
                while(i<curr.length()-1 && (curr.charAt(i) == curr.charAt(i+1))){
                    i=i+1;
                    currcharcount+=1;                    
                }
                next += currcharcount + "" + curr.charAt(i);
                i=i+1;
            }
            curr=next;
        }
        return curr;
    }
}
