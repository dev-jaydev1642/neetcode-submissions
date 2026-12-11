class Solution {
    public int lengthOfLongestSubstring(String s) {
        if (s == null || s.length() == 0) return 0;

        Map<Character, Integer> map = new HashMap<>();

        int left = 0, maxLength = 0;

        for (int right = 0; right <s.length(); right++) {
            char currChar = s.charAt(right);

            if (map.containsKey(currChar)) left = Math.max(left, map.get(currChar) + 1);
            map.put(currChar, right);
            maxLength = Math.max(maxLength, right - left + 1);
        }
        
        return maxLength;
    }
}
