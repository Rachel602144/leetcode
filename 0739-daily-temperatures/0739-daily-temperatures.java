class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<int[]> st=new Stack<>();
        int n=temperatures.length;
        int[] arr=new int[n];
        for(int i=n-1;i>=0;i--){
            if(st.size()==0){
                arr[i]=0;
            }
            else if(st.size()>0 && st.peek()[0]>temperatures[i]){
                arr[i]=st.peek()[1]-i;
            }
            else if(st.size()>0 && st.peek()[0]<=temperatures[i]){
                while(st.size()>0 && st.peek()[0]<=temperatures[i]){
                    st.pop();
                }
                if(st.size()==0){
                    arr[i]=0;
                }
                else{
                    arr[i]=st.peek()[1]-i;
                }
            }
            st.push(new int[]{temperatures[i],i});
        }
        return arr;
    }
}