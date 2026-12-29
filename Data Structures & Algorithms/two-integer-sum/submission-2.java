class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> integers = new HashMap<>();
        
        for(int i = 0; i<nums.length;i++) {
            int value = target - nums[i];
            if(integers.containsKey(value)) return new int[]{integers.get(value), i};
            integers.put(nums[i],i);
        }
        return new int[0];
    }
}
