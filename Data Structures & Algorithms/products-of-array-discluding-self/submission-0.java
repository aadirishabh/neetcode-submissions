class Solution {
    public int[] productExceptSelf(int[] nums) {
         int length = nums.length;
        int[] left = new int[length];
        int[] right = new int[length];
        left[0] = 1;
        right[length-1] = 1;
        
        for(int i = 1; i<length; i++){
            left[i] = left[i-1] * nums[i-1];
            right[length-i-1] = right[length - i] * nums[length - i]; 
        }
        
        for( int j =0 ;j<length;j++) {
            nums[j] = left[j] * right[j];
        }
        return nums;
    }
}  
