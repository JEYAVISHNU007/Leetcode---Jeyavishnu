// Last updated: 19/12/2026, 21:41:20
class Solution {
    public String decodeString(String s) {

        Stack<Integer> st = new Stack<>();
        Stack<StringBuilder> sbs = new Stack<>();

        int k = 0;
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char c = s.charAt(i);

            // Build the number
            if (Character.isDigit(c)) {
                k = k * 10 + (c - '0');
            }

            // Opening bracket
            else if (c == '[') {
                st.push(k);
                sbs.push(sb);

                k = 0;
                sb = new StringBuilder();
            }

            // Closing bracket
            else if (c == ']') {

                StringBuilder decoded = sbs.pop();
                int repeat = st.pop();

                for (int j = 0; j < repeat; j++) {
                    decoded.append(sb);
                }

                sb = decoded;
            }

            // Normal character
            else {
                sb.append(c);
            }
        }

        return sb.toString();
    }
}