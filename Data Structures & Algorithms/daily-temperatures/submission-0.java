class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] temp = new int[temperatures.length];

        Deque<Integer> myStack = new ArrayDeque<>();

        for(int i =0 ; i<temperatures.length;i++){
            while(!myStack.isEmpty() && temperatures[i] > temperatures[myStack.peek()]) {
                int prevIndex = myStack.pop();
                int waitTime = i - prevIndex;
                temp[prevIndex] = waitTime;
            }
            myStack.push(i);
        }
        return temp;
    }
}
