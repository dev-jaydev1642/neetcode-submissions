class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        if (n <= 1) return 0;

        Arrays.sort(intervals,(a, b) -> Integer.compare(a[1], b[1]));

        int prevEnd = intervals[0][1];
        int removalCount = 0;

        for (int i = 1; i < n; i++) {
            if (intervals[i][0] < prevEnd) removalCount++;
            else prevEnd = intervals[i][1];
        }

        return removalCount;
    }
}
