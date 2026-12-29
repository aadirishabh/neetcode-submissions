class Solution {
    public int longestConsecutive(int[] nums) {
         Set<Integer> set = new HashSet<>();
        for (int x : nums) set.add(x);

        int longest = 0;
        for(int i : set){
            if(!set.contains(i-1)) { //start of sequence
                int length = 1;
                while (set.contains(i+length)){
                    length++;
                }
                longest = Math.max(length,longest);
            }
        }
        return longest;
    }
}
