class Solution {
    public int f(int[] nums) {
        int n = nums.length;
        int prev = nums[0];
        int prev2 = 0;

        for(int i=1; i<n; i++) {
            int pick = nums[i];
            if(i>1) pick += prev2;

            int notpick = 0 + prev;

            int curi = Math.max(pick, notpick);
            prev2 = prev;
            prev = curi;
        }

        return prev;
    }
    public int rob(int[] nums) {
        int n = nums.length;
        if(n==1) return nums[0];
        int firstHalf = f(Arrays.copyOfRange(nums, 0, n-1));
        int secondHalf = f(Arrays.copyOfRange(nums, 1, n));

        return Math.max(firstHalf, secondHalf);
    }
}
