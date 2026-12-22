class Solution {
    public int maxSubArray(int[] nums) {
        int sum=0,maxSum=nums[0];
        for(int n:nums) {
            sum = Math.max(sum+n, n);
            maxSum = Math.max(maxSum, sum);
        }

        return maxSum;
    }
}
