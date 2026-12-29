class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int maxLength = 0;
        int[] count = new int[26];
        int maxFrequency = 0;

        for (int right = 0; right < s.length(); right++) {
            maxFrequency = Math.max(maxFrequency, ++count[s.charAt(right) - 'A']); //maximum frequency of a character

            while ((right - left + 1) - maxFrequency > k) {
                //substring length is greater than number of changes allowed
                //remove chars from the left
                //move left ahead

                count[s.charAt(left) - 'A']--;
                left++;
            }
            maxLength = Math.max(maxLength, right-left+1);
        }
        return maxLength;
    }
}
