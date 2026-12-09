class Solution {
    public int search(int[] a, int target) {
        int left = 0, right = a.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (a[mid] == target) return mid;
            if (a[left] <= a[mid]) {
                if (target < a[mid] && target >= a[left]) right = mid - 1;
                else left = mid + 1;
            } else {
                if (target > a[mid] && target <= a[right]) left = mid + 1;
                else right = mid - 1;
            }
        }

        return -1;
    }
}
