class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> st=new Stack<>();
        int n=tokens.length;
        for(int i=0;i<n;i++){
            if(tokens[i].equals("+")||
               tokens[i].equals("-")||
               tokens[i].equals("*")||
               tokens[i].equals("/")){
                int num2=st.pop();
                int num1=st.pop();
                int result=0;
                if(tokens[i].equals("+")){
                    result=num1+num2;
                }
                else if(tokens[i].equals("-")){
                    result=num1-num2;
                }
                else if(tokens[i].equals("*")){
                    result=num1*num2;
                }
                else if(tokens[i].equals("/")){
                    result=num1/num2;
                }
                st.push(result);
            }
            else{
                st.push(Integer.parseInt(tokens[i]));
            }
        }
        return st.pop();
    }
}