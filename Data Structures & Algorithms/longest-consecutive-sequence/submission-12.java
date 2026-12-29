class Solution {
    public int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int maxLength = 0;

        Set<Integer> set = new HashSet<>();

        for (int num : nums) set.add(num);

        for (int num : set) {
            if (!set.contains(num - 1)) {
                int currNum = num, currLength = 1;
                while (set.contains(currNum + 1)) {
                    currLength++;
                    currNum++;
                }
                maxLength = Math.max(currLength, maxLength);
            }
        }
        return maxLength;
    }
}
