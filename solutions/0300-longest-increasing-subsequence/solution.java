class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;

        int[] LIS = new int[n];
        LIS[n-1] = 1;

        for(int i=n-1; i>=0; i--) {
            LIS[i]=1;
            for(int j=i+1; j<n; j++) {
                if(nums[i] < nums[j]) {
                    LIS[i] = Math.max(LIS[i], 1 + LIS[j]);
                }
            }
        }

        Arrays.sort(LIS);
        return LIS[LIS.length-1];
    }
}
