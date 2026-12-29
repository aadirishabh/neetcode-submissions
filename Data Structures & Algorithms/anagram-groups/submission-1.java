class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        HashMap<String, List<String>> resultMap = new HashMap<>();

        for (String str : strs) {
            int[] strArray = new int[26];
            for (int i = 0; i < str.length(); i++) {
                strArray[str.charAt(i) - 'a']++;
            }

            String key = Arrays.toString(strArray);

            if (resultMap.containsKey(key)) {
                List<String> stringList = resultMap.get(key);
                stringList.add(str);
                resultMap.put(key, stringList);
            } else {
                List<String> arrayList = new ArrayList<>();
                arrayList.add(str);
                resultMap.put(key, arrayList);
            }
        }
        System.gc();
        return resultMap.values().stream().toList();
    }
    
}
