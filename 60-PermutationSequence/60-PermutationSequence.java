// Last updated: 19/12/2026, 21:46:04
class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> numbers=new ArrayList<>();
        int fact=1;

        for(int i=1;i<n;i++){
            fact *=i;
            numbers.add(i);
        }
        numbers.add(n);
        StringBuilder ans = new StringBuilder();

        k--;
        while(true){
            ans.append(numbers.get(k / fact));   
            numbers.remove(k/fact);     
            if (numbers.size() == 0)
                break;

            k = k % fact;
            fact = fact / numbers.size();
        }

        return ans.toString();
    }
}