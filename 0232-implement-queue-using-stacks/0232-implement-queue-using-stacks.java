class MyQueue {

    Stack<Integer> stack;

    public MyQueue() {
        stack=new Stack<>();
    }
    
    public void push(int x) {
        stack.push(x);
    }
    
    public int pop() {
        Stack<Integer> a=new Stack<>();
        int res=0;
        if(!stack.isEmpty()){
            while(stack.size()!=1){
                a.push(stack.pop());
            }
            res=stack.pop();
        }
        while(!a.isEmpty()){
            stack.push(a.pop());
        }
        return res;
    }
    
    public int peek() {
        Stack<Integer> a=new Stack<>();
        int res=0;
        while(!stack.isEmpty()){
            a.push(stack.pop());
        }
        if(!a.isEmpty()){
            res=a.peek();
        }
        while(!a.isEmpty()){
            stack.push(a.pop());
        }
        return res;
    }
    
    public boolean empty() {
        return stack.isEmpty();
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