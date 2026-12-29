class Solution {
    public boolean hasDuplicate(int[] nums) {
        
       //HashSet
        //if hashset has it, return false;
        int length = nums.length;
        HashSet<Integer> hash = new HashSet<>();
        int i=0;
        while (i<length) {
            if(hash.contains(nums[i])) {
                return true;
            } else hash.add(nums[i]);
            i++;
        }
        return false;

    }
}