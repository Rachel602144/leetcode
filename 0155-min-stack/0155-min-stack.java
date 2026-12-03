class MinStack {
    Stack<Integer> s;
    Stack<Integer> ss;

    public MinStack() {
        s=new Stack<>();
        ss=new Stack<>();
    }
    
    public void push(int value) {
        s.push(value);
        if(ss.size()==0 || value<=ss.peek()){
            ss.push(value);
        }
    }
    public int top() {
        return s.peek();
    }
    
    public void pop() {
        if(s.size()==0){
            return;
        }
        int ans=s.peek();
        if(ss.peek()==ans){
            ss.pop();
        }
        s.pop();
    }
    

    public int getMin() {
        return ss.peek();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */