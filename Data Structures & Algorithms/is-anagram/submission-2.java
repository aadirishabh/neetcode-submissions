class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        
        int[] sl = new int[26];
        int[] tl = new int[26];
        
        for(char c: s.toCharArray()) sl[c - 'a']++;
        for(char c: t.toCharArray()) tl[c - 'a']++;
        
        return Arrays.equals(sl, tl);
    }
}
