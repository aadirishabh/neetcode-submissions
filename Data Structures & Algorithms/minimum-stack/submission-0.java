class MinStack {

    Stack<Integer> myStack = new Stack<>();
   Stack<Integer> minStack = new Stack<>();

    public void push(int val) {

        myStack.push(val);

        if(minStack.isEmpty() || val <= minStack.peek()) minStack.push(val);
    }

    public void pop() {

        int val = myStack.pop();
        if(val == minStack.peek()) minStack.pop();
        
    }

    public int top() {

        return myStack.peek();
    }

    public int getMin() {

        return minStack.peek();
    }
}