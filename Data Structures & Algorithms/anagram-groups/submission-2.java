class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
           HashMap<String, List<String>> resultMap = new HashMap<>();

        for (String str : strs) {
            int[] strArray = new int[26];
            for (int i = 0; i < str.length(); i++) {
                strArray[str.charAt(i) - 'a']++;
            }

            String key = Arrays.toString(strArray);
            resultMap.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }
        System.gc();
        return new ArrayList<>(resultMap.values());
    }
    
}
