class Solution {
    public int[] countBits(int n) {
        int[] a = new int[n+1];
        int j = 1;
        while(j<=n) {
            a[j]=1;
            j*=2;
        }
        int hp = 0;
        for(j=1;j<=n;j++) {
            if(a[j]==1) {
                hp = j;
            } else {
                a[j] = 1 + a[j-hp];
            }
        }
        return a;
    }
}
