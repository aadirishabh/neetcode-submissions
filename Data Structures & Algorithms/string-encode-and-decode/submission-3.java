class Solution {

    public String encode(List<String> strs) {

        StringBuilder res = new StringBuilder();
        for(String s : strs) {
            int length = s.length();
            res.append(length).append("#").append(s);
        }
        return res.toString();
    }

    public List<String> decode(String str) {

        List<String> stringList = new ArrayList<>();
        int i = 0;
        while (i < str.length()) {
            int j = i;
            while (str.charAt(j) != '#') j++;
            int length = Integer.parseInt(str.substring(i,j));

            int start = j+1;
            String subString = str.substring(start, start+length);
            i = start + length;
            stringList.add(subString);
        }
        System.gc();
        return stringList;
    }
}
