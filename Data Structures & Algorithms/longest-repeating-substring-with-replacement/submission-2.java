class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0, maxlength = 0, maxfrequency = 0;
        int[] counts = new int[26];

        for (int right = 0; right < s.length(); right++) {
            char currchar = s.charAt(right);
            counts[currchar - 'A']++;
            
            maxfrequency = Math.max(maxfrequency, counts[currchar - 'A']);

            if ((right - left + 1) - maxfrequency > k) {
                counts[s.charAt(left) -'A']--;
                left++;
            }

            maxlength = Math.max(maxlength, right - left + 1);
        }

        return maxlength;
    }
}
