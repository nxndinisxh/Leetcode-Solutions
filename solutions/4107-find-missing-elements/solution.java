class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        HashSet<Integer> set = new HashSet<>();

        for(int ele : nums) {
            min = Math.min(ele, min);
            max = Math.max(ele, max);
            set.add(ele);
        }

        List<Integer> ans = new ArrayList<>();

        for(int i=min+1; i <= max; i++) {
            if(!set.contains(i)) {
                ans.add(i);
            }
        }

        return ans;
    }
}
