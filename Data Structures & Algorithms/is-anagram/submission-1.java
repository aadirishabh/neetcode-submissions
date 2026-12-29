class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        HashMap<Character, Integer> a = new HashMap<>();
        HashMap<Character, Integer> b = new HashMap<>();


        for (int i = 0; i < s.length(); i++) {
            a.put(s.charAt(i), a.getOrDefault(s.charAt(i), 0) + 1);
            b.put(t.charAt(i), b.getOrDefault(t.charAt(i), 0) + 1);
        }
        
        for(char aa : a.keySet()) {
            if(!Objects.equals(a.get(aa), b.getOrDefault(aa, 0))) return false;
        }

        return true;
    }
}
