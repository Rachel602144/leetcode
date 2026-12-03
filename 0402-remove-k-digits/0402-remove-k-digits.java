
class Solution {
    public String removeKdigits(String num, int k) {

        Stack<Character> st = new Stack<>();

        for (int i = 0; i < num.length(); i++) {

            while (!st.empty() && k > 0 &&
                   st.peek() > num.charAt(i)) {

                st.pop();
                k--;
            }

            st.push(num.charAt(i));
        }

        while (k > 0) {
            st.pop();
            k--;
        }

        if (st.empty()) {
            return "0";
        }

        String res = "";

        while (!st.isEmpty()) {
            res = st.pop() + res;
        }
        res = res.replaceFirst("^0+", "");

        if (res.equals("")) {
            return "0";
        }

        return res;
    }
}
