class Solution {
    public int maxArea(int[] heights) {
        if (heights == null || heights.length == 0) return 0;

        int left = 0, right = heights.length - 1;
        int result = 0;

        while (left < right) {
            int width = right - left;
            int height = Math.min(heights[left], heights[right]);
            result = Math.max(result, width * height);
            
            if (heights[left] < heights[right]) left++;
            else right--;
        }

        return result;
    }
}
