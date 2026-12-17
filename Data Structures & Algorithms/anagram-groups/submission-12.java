class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) return new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] currChar = s.toCharArray();
            Arrays.sort(currChar);
            String sortedString = new String(currChar);
            map.computeIfAbsent(sortedString, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}
