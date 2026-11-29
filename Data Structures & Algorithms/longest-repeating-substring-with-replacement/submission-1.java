class Solution {
    public int characterReplacement(String s, int k) {
        if (s == null || s.length() == 0) return 0;
        int left = 0, maxlength = 0, maxFrequency = 0; 
        int[] counts = new int[26];

        for (int right = 0; right < s.length(); right++) {
            char currchar = s.charAt(right);
            counts[currchar - 'A']++;

            maxFrequency = Math.max(maxFrequency, counts[currchar - 'A']);

            while ((right - left + 1) - maxFrequency > k) counts[s.charAt(left++) - 'A']--;

            maxlength = Math.max(maxlength, right - left + 1);
        }

        return maxlength;
    }
}
