class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int maxLength = 0;

        for (int num : set) {
            // Only start counting if 'num' is the beginning of a sequence
            if (!set.contains(num - 1)) {
                int currNum = num;
                int currLength = 1;

                while (set.contains(currNum + 1)) {
                    currNum++;
                    currLength++;
                }

                maxLength = Math.max(currLength, maxLength);
            } // <-- Closing brace moved here
        }

        return maxLength;
    }
}
