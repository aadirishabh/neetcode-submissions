class Solution {
    public int trap(int[] height) {
         int n = height.length;

        int water = 0;

        int left = 0; //leftPointer
        int right = n-1; //rightPointer
        int leftMax = 0; //max height seen from left side yet
        int rightMax = 0; //max height seen from right side yet

        while(left < right) { //we process bars one by one - moving inwards from both ends
            //if left bar is shorter, it will trap water from current bar - process the left bar for this loop
            if(height[left] < height[right]) {
                if(height[left] >= leftMax) leftMax = height[left]; //its a taller bar, it becomes the wall
                else water += leftMax - height[left]; //if its not the taller bar, it stores water
                left++;
            } else { //right bar is shorter, process the right bar
                if(height[right] >= rightMax) rightMax = height[right]; //its a taller bar, it becomes the wall
                else water += rightMax - height[right]; //if its not the taller bar, it stores water
                right--;
            }
        }
        return water;
    }
}
