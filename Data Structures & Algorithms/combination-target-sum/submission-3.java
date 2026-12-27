class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), nums, target, 0);
        return result;
    }

    public void backtrack(List<List<Integer>> result, List<Integer> currList, int[] nums, int remain, int start) {
        if (remain < 0) return;

        if (remain == 0) {
            result.add(new ArrayList<>(currList));
            return;
        }

        for (int i = start; i < nums.length; i++) {
            currList.add(nums[i]);
            backtrack(result, currList, nums, remain - nums[i], i);
            currList.removeLast();
        }
    }

}
