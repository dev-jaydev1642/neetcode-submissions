class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] str = s.toCharArray();
            Arrays.sort(str);
            String sortedStr = new String(str);
            map.computeIfAbsent(sortedStr, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
