class Solution {
    public boolean check(int num, int t) {
        int prod=1;
        while(num!=0) {
            int ld = num%10;
            prod *= ld;
            num /= 10;

            if(prod == 0) break;
        }

        return (prod%t == 0);
    }
    public int smallestNumber(int n, int t) {
        int num = n;
        while(!check(num, t)) {
            num++;
        }

        return num;
    }
}
