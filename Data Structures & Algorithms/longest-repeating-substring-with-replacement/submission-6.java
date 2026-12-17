class Solution {
    public int characterReplacement(String s, int k) {
        if (s == null || s.length() == 0) return 0;

        int left = 0, maxLength = 0, maxFrequency = 0;
        int[] charCounts = new int[26];

        for (int right = 0; right < s.length(); right++) {
            char currChar = s.charAt(right);
            charCounts[currChar - 'A']++;
            maxFrequency = Math.max(maxFrequency, charCounts[currChar - 'A']);
            if ((right - left + 1) - maxFrequency > k) {
                charCounts[s.charAt(left) - 'A']--;
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}
