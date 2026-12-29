class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagrams = new HashMap<>();
        for(String str : strs) {
            int[] charCount = new int[26];

            for(char c: str.toCharArray()) charCount[c - 'a']++;
            
            String key = Arrays.toString(charCount);
            anagrams.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(anagrams.values());
    }
    
}
