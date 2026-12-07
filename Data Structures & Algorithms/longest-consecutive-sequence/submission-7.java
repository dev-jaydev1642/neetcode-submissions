class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        Set<Integer> set = new HashSet<>();

        for (int num : nums) set.add(num);

        int maxLength = 0;

        for (int num : set) {
            if (!set.contains(num - 1)) {
                int currLength = 1, currNum = num;

                while (set.contains(currNum + 1)) {
                    currLength++;
                    currNum = currNum + 1;
                }

                maxLength = Math.max(currLength, maxLength);
            }
            
        }

        return maxLength;
    }
}
