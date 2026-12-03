/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        int n = intervals.size();

        if (intervals == null || n <= 1) return true;

        Collections.sort(intervals, (a, b) -> Integer.compare(a.end, b.end));

        Interval prev = intervals.getFirst();

        for (int  i = 1; i < n; i++) {
            Interval curr = intervals.get(i);
            if (curr.start < prev.end) return false;
            prev = curr;        
        }

        return true;
    }
}
