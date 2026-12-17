class Solution {

    public String encode(List<String> strs) {
        if (strs == null || strs.size() == 0) return "";
        StringBuilder sb = new StringBuilder();
        for (String s : strs) {
            sb.append(s.length()).append("#").append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        if (str == null || str.length() == 0) return new ArrayList<>();
            List<String> result = new ArrayList<>();
            int i = 0;
            while (i < str.length()) {
            int delimiterPosition = str.indexOf("#", i);
            int length = Integer.parseInt(str.substring(i, delimiterPosition));
            i = delimiterPosition + 1;
            String s = str.substring(i, i + length);
            i = i + length;
            result.add(s);
        }
        return result;
    }
}
