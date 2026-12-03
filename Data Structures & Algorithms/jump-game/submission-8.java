class Solution {
    public boolean canJump(int[] nums) {
        if (nums == null || nums.length == 0) return false;

        int maxSoFar = 0;

        for (int i = 0; i < nums.length; i++) {
            if (i > maxSoFar) return false;
            maxSoFar = Math.max(maxSoFar, i + nums[i]);
            if (maxSoFar >= nums.length - 1) return true;
        }

        return false;
    }
}
