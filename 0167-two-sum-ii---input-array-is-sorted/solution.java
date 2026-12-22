class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int low=0, high=numbers.length-1;
        while(low<high) {
            int sum=numbers[low]+numbers[high];
            if(target>sum) low++;
            else if(target<sum) high--;
            else if(target==sum) break;
        }

        return new int[]{++low, ++high};
    }
}
