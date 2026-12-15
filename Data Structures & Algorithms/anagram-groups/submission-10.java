class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) return new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();

        for (String s : strs) {
            char[] currString = s.toCharArray();
            Arrays.sort(currString);
            String sortedString = new String(currString);
            map.computeIfAbsent(sortedString, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(map.values());
    }
}
