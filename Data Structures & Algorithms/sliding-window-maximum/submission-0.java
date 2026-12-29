class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int length = nums.length;
        int[] maxWindow = new int[length-k+1];

        Deque<Integer> deque = new ArrayDeque<>(); //this stores indexes of the biggest numbers, not the numbers

        for(int right = 0;right<length;right++) {
            if(!deque.isEmpty() && deque.peekFirst() <= right - k) deque.pollFirst(); //if size of deque is bigger than required size, drop the front element

            while(!deque.isEmpty() && nums[deque.peekLast()] <= nums[right]) deque.pollLast();

            deque.offerLast(right);

            if(right >= k-1) //the window is complete, we need to pick max now - front is the max, as right most number has removed everything from the back smaller to it
                maxWindow[right - k + 1] = nums[deque.peekFirst()];
        }
        return maxWindow;
    }
}
