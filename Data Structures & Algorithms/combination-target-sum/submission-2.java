class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), target, nums, 0);
        return result;
    }

    private void backtrack(List<List<Integer>> result, List<Integer> currList, int remain, int[] nums, int start) {
        if (remain < 0) return;
        if (remain == 0) {
            result.add(new ArrayList<>(currList));
            return;
        }
        for (int i = start; i < nums.length; i++) {
            currList.add(nums[i]);
            backtrack(result, currList, remain - nums[i], nums, i);
            currList.removeLast();
        }
    }    
}
