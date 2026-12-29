class Solution {
    public int lengthOfLongestSubstring(String s) {
        int[] lastSeen = new int[128]; //ASCII, used to store index + 1
        int left = 0;
        int best = 0;

        for(int right = 0;right<s.length();right++) {
            char c = s.charAt(right);
            left = Math.max(left, lastSeen[c]); //current character vs when it was last seen - if it's seen again, use the current occurrence
            lastSeen[c] = right + 1; //store the value
            best = Math.max(best, right-left+1);
        }
        return best;
    }
}
