class Solution {
    public int countBinarySubstrings(String s) {
        int n=s.length();

        int[] freq = new int[n];
        int k=0;
        freq[0] = 1;

        int ans = 0;
        
        for(int i=1; i<n; i++) {
            if(s.charAt(i) != s.charAt(i-1)) {
                freq[++k] = 1;
                continue;
            } else {
                freq[k]++;
            }
        }

        freq = Arrays.copyOf(freq, k+1);

        for(int i=1; i<freq.length; i++) {
            ans += Math.min(freq[i], freq[i-1]);
        }

        return ans;
    }
}
