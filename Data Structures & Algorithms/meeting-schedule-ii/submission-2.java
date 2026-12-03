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
    public int minMeetingRooms(List<Interval> intervals) {
        int n = intervals.size();

        if (intervals == null || n == 0) return 0;

        int[] endTime = new int[n], startTime = new int[n];

        for (int i = 0; i < n; i++) {
            Interval curr = intervals.get(i);
            endTime[i] = curr.end;
            startTime[i] = curr.start;
        }

        Arrays.sort(endTime);
        Arrays.sort(startTime);

        int endPoint = 0, roomsNeeded = 0;

        for (int startPoint = 0; startPoint < n; startPoint++) {
            if (startTime[startPoint] < endTime[endPoint]) roomsNeeded++;
            else endPoint++;
        }

        return roomsNeeded;
    }
}
