class Solution {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;

        if(n==0) return new int[0][0];

        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        int[][] result = new int[n][2];
        result[0] = intervals[0];
        int k=0;

        for(int i=1; i<n; i++) {
            if(result[k][1] >= intervals[i][0]) {
                result[k][0] = Math.min(intervals[i][0], result[k][0]);
                result[k][1] = Math.max(intervals[i][1], result[k][1]);
            } else {
                k++;
                result[k] = intervals[i];
            }
        }
        k++;

        return Arrays.copyOf(result, k);
    }
}
