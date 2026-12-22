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

        if (intervals == null || intervals.isEmpty()) {
            return 0;
        }

        // Sort by start time
        intervals.sort((a, b) -> a.start - b.start);

        // Min Heap stores ending times
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (Interval meeting : intervals) {

            // Reuse room if previous meeting has ended
            if (!pq.isEmpty() && pq.peek() <= meeting.start) {
                pq.poll();
            }

            // Allocate room for current meeting
            pq.offer(meeting.end);
        }

        return pq.size();
    }
}

