class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        if(intervals.length == 0) return 0;

        Arrays.sort(intervals, (a, b) -> 
            Integer.compare(a[1], b[1])
        );

        int n = intervals.length;
        int freeTime = intervals[0][1];
        int result = 0;

        for(int i=1; i<n; i++) {
            if(intervals[i][0] < freeTime) {
                result++;
            } else {
                freeTime = intervals[i][1];
            }
        }

        return result;
    }
}
