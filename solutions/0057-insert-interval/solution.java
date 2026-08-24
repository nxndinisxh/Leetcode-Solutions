class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int n = intervals.length;
        int[][] result = new int[n+1][2];
        int k=0, i=0;

        while(i<n && intervals[i][1] < newInterval[0]) {
            result[k++] = intervals[i++];
        }

        while(i<n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(intervals[i][0], newInterval[0]);
            newInterval[1] = Math.max(intervals[i][1], newInterval[1]);
            i++;
        }

        result[k++] = newInterval;

        while(i<n){
            result[k++] = intervals[i++];
        }

        return Arrays.copyOf(result, k);
    }
}
