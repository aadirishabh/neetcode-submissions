class Solution {
    public String minWindow(String s, String t) {
        int[] charCount = new int[128];

        for(char c : t.toCharArray()) charCount[c]++;

        int missing = t.length(); //these many characters are missing from the window
        int left = 0, bestStart = 0, bestLen = Integer.MAX_VALUE;

        for(int right = 0;right<s.length();right++){
            if(charCount[s.charAt(right)]-- > 0) missing--;

            while(missing == 0) {//valid window size
                if(right - left + 1 <bestLen) {
                    bestLen = right - left + 1;
                    bestStart = left;
                }
                if(++charCount[s.charAt(left)] > 0) missing++; //dropped a necessary character, need to get it from the if block above
                left++;
            }
        }

        return bestLen == Integer.MAX_VALUE ? "" : (s.substring(bestStart, bestStart + bestLen));
    }
}
