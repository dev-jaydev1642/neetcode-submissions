class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxlength = 0, left = 0;
        Map<Character, Integer> map = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {
            char currChar = s.charAt(right);
            if (map.containsKey(currChar)) left = Math.max(left, map.get(currChar) + 1);
            map.put(currChar, right);
            maxlength = Math.max(maxlength, right - left + 1);
        }

        return maxlength;
    }
}
