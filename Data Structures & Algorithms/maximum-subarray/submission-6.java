class Solution {
    public int maxSubArray(int[] nums) {
        if (nums == null || nums.length == 0) return -1;

        int maxSoFar = nums[0], currMax = 0;

        for (int i = 0; i < nums.length; i++) {
            currMax = Math.max(nums[i], currMax + nums[i]);
            maxSoFar = Math.max(maxSoFar, currMax);
        }

        return maxSoFar;
    }
}
