class Solution {
    public int search(int[] n, int target) {
        int left = 0, right = n.length - 1;

        while(left<right) {
            int mid = left + (right - left) / 2;

            if (n[mid] > n[right]) left = mid + 1;
            else right = mid;
        }

        int pivot = left;
        int last = n.length-1;

        //left is at the cut now
        if(target >= n[pivot] && target <= n[last]) {
            //search in right part of array
            return binarySearch(n, target, pivot, last);
        } else return binarySearch(n, target, 0, pivot-1);
    }

    private int binarySearch(int[] nums, int target, int left, int right){
        if (nums == null) return -1;
        if(left <= right) {

            int mid = left + (right - left) / 2;
            if (nums[mid] == target) return mid;
            else if (nums[mid] > target) return binarySearch(nums, target, left, mid - 1);
            else return binarySearch(nums, target, mid + 1, right);
        }
        return -1;
    }
}
