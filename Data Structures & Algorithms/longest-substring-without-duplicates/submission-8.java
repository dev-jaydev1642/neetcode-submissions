class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxlength = 0, left = 0;
        Map<Character, Integer> map = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {
            char currchar = s.charAt(right);
            if (map.containsKey(currchar)) left = Math.max(left, map.get(currchar) + 1);
            map.put(currchar, right);
            maxlength = Math.max(maxlength, right - left + 1);
        }

        return maxlength;
    }
}
