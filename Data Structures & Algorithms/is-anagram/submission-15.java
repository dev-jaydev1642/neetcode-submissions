class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        Map<Character, Integer> countMap = new HashMap<>();
        for (char ch : s.toCharArray()) countMap.put(ch, countMap.getOrDefault(ch, 0) + 1);
        for (char ch : t.toCharArray()) countMap.put(ch, countMap.getOrDefault(ch, 0) - 1);
        for (Map.Entry<Character, Integer> entry : countMap.entrySet()) {
            if (entry.getValue() != 0) return false;
        }
        return true;
    }
}
