// Last updated: 19/12/2026, 21:43:43
class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        for(String c:tokens){

        
        if(c.equals("+")){
            st.push(st.pop()+st.pop());
        }
        else if(c.equals("-")){
            int first=st.pop();
            int second=st.pop();
            st.push(second-first);
        }
        else if(c.equals("*")){
            st.push(st.pop()*st.pop());
        }
        else if(c.equals("/")){
            int second=st.pop();
            int first=st.pop();
            st.push(first/second);
        }
        else{
            st.push(Integer.parseInt(c));
        }
    }
    return st.peek();
}
}