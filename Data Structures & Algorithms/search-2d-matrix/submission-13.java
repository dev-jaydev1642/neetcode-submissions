class Solution {
    private boolean binarySearch(int[] matrix, int target) {
        int low = 0, high = matrix.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (matrix[mid] == target) return true;
            if (target > matrix[mid]) low = mid + 1;
            else high = mid - 1;
        }

        return false;
    }

    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int low = 0, high = n - 1;
        int rows = -1;

        while (low <= high) {
            int mid = low + (high - low ) / 2;
            if (matrix[mid][0] == target) return true;
            if (target > matrix[mid][0]) {
                rows = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (rows == -1) return false;

        return binarySearch(matrix[rows], target);
    }
}
