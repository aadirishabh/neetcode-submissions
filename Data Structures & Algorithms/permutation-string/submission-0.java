class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int l1 = s1.length();
        int l2 = s2.length();
        if (l1 > l2) return false; //subString can't be bigger than superString

        int[] need = new int[26];
        int[] have = new int[26];

        for (int i = 0; i < l1; i++) {
            need[s1.charAt(i) - 'a']++;
            have[s2.charAt(i) - 'a']++; //this becomes our very first window, with each character's number of occurrence unordered
        }

        if (Arrays.equals(need, have)) return true;

        for (int right = l1; right < l2; right++) {
            //start from next substring of same size

            //add rightmost character to have, as need is constant now
            have[s2.charAt(right) - 'a']++;
            have[s2.charAt(right - l1) - 'a']--; //remove the previous character at the left most part of the string

            if (Arrays.equals(need, have)) return true;
        }
        return false;
    }
}
