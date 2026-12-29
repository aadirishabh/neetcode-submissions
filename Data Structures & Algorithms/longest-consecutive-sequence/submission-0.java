class Solution {
    public int longestConsecutive(int[] nums) {
         Set<Integer> set = new HashSet<>();
        for (int x : nums) set.add(x);

        int longest = 0;
        for(int i : set){
            if(!set.contains(i-1)) { //start of sequence
                int length = 1;
                int current = i;
                while (set.contains(current+1)){
                    current++;
                    length++;
                }
                longest = Math.max(length,longest);
            }
        }
        return longest;
    }
}
