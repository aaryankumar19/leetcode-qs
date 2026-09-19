class MinStack {
    private Stack<Integer> s;
    private Stack<Integer> min;

    public MinStack() {
        s = new Stack<Integer>();
        min = new Stack<Integer>();
    }
    
    public void push(int value) {
        s.push(value);

        if(min.empty() || value<=min.peek()){
            min.push(value);
        }
    }
    
    public void pop() {

        // Ima idiot, here we are comparing two objects/
        // so fucking use .equals()
        if(s.peek().equals(min.peek())){
            min.pop();
        }
        s.pop();
    }
    
    public int top() {
        return s.peek();
    }
    
    public int getMin() {
        return min.peek();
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