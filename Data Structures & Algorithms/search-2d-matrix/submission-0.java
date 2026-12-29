class Solution {
     public static boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;

        return search(matrix, target, 0, n-1);
    }

    static boolean search(int[][] matrix, int target,int up, int down){

        if(up > down) return false;

        int mid = up + (down-up)/2;
        int last = matrix[mid].length - 1;

         if(matrix[mid][0] > target) return search(matrix, target, up, mid - 1);
        else if(matrix[mid][last] < target) return search(matrix, target, mid+1, down);
        else {
             //its in this
             int[] row = matrix[mid];
             return bs(row,target,0,last);
         }
    }

    static boolean bs(int[] nums, int target, int left, int right) {
        if (nums == null) return false;
        if (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) return true;
            else if (nums[mid] < target) return bs(nums, target, mid + 1, right);
            else return bs(nums, target, left, mid - 1);
        }
        return false;
    }
}
