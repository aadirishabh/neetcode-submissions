class Solution {
    public int maxArea(int[] height) {
        int maxArea = 0;
        int left = 0;
        int right = height.length - 1;
        while(left < right) {
            int maxHeightOfArea = Math.min(height[left], height[right]);
            int length = right - left;
            int area = maxHeightOfArea * length;
            maxArea = Math.max(area,maxArea);
            if (height[left] > height[right]) right--;
            else left++;
        }
            return maxArea;
    }
}
