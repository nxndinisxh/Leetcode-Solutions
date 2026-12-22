class Solution {
    public int findMin(int[] nums) {
        int minimum=Integer.MAX_VALUE;
        int n=nums.length;
        int low=0, high=n-1;
        while(low<=high) {
            int mid=(low+high)/2;
            if(nums[mid]>=nums[low]) {
                minimum=Math.min(nums[low], minimum);
                low=mid+1;
            }
            else if(nums[mid]<nums[high]) {
                minimum=Math.min(nums[mid], minimum);
                high=mid-1;
            }
        }

        return minimum;
    }
}
