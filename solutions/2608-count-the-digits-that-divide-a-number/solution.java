class Solution {
    public int countDigits(int num) {
        int tmp = num, count = 0, ld;
        while(tmp!=0) {
            ld = tmp%10;
            tmp /= 10;
            if(num % ld == 0) {
                count++;
            }
        }
        return count;
    }
}
