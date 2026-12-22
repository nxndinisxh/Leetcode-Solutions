class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);

        for(int i=0; i<nums.length; i++) {
            if(i>0 && nums[i]==nums[i-1]) continue;
            int low=i+1, high=nums.length-1;
            while(low<high) {
                int threeSum = nums[i] + nums[low] + nums[high];
                if(threeSum>0) high--;
                else if(threeSum<0) low++;
                else {
                    res.add(Arrays.asList(nums[i], nums[low], nums[high]));
                    low++;
                    while(nums[low] == nums[low-1] && low<high)
                        low++;
                }
            }
        }

        return res;
    }
}
