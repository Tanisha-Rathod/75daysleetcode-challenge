class MyQueue {
    private Stack<Integer> input;
    private Stack<Integer> output;

private int peekel;
    public MyQueue() {
        input = new Stack<>();
        output = new Stack<>();
    }
    
    public void push(int x) {
        if(input.empty()){
            peekel = x;
        }
        input.push(x);
    }
    
    public int pop() {
        if(output.empty()){
            while(!input.empty()){
                output.push(input.pop());
            }
        }
        int val =  output.pop();
        return val;
    }
    
    public int peek() {
        if(output.isEmpty()){
            return peekel;
        }
        return output.peek();
        
    }
    
    public boolean empty() {
        if(input.empty() &&output.empty()){
            return true;
        }
        return false;
    }
}

/**
 * Your MyQueue object will be instantiated and called as such:
 * MyQueue obj = new MyQueue();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.peek();
 * boolean param_4 = obj.empty();
 */