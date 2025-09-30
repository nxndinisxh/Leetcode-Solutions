class Solution {
    public int triangularSum(int[] nums) {
        int[] subArray = nums;
        int n = nums.length;
        while(n > 1) {
            for(int i = 0, j = 0; i < nums.length-1 && j < subArray.length; i++, j++) {
                subArray[j] = (nums[i] + nums[i+1]) % 10;
            }
            nums = subArray;
            n--;
        }
        return subArray[0];
    }
}
