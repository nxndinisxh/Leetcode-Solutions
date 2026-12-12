class Solution {
    public boolean isPalindrome(String s, int i, int j) {
        if(i>=j)
            return true;

        if(s.charAt(i) == s.charAt(j)) {
            return isPalindrome(s, i+1, j-1);
        }
        else 
            return false;
    }
    public String longestPalindrome(String s) {
        int n = s.length();
        int maxLen = 0;
        int start_i = 0;

        for(int i=0; i<n; i++) {
            int j=0;
            while(i-j>=0 && i+j<n && isPalindrome(s, i-j, i+j)){
                int len = 2*j + 1;
                if(len>maxLen) {
                    maxLen = len;
                    start_i = i-j;
                }
                j++;
            }

            j=0;
            while(i-j>=0 && i+j+1<n && isPalindrome(s, i-j, i+j+1)){
                int len = 2*j + 2;
                if(len>maxLen) {
                    maxLen = len;
                    start_i = i-j;
                }
                j++;
            }
        }
        return s.substring(start_i, start_i+maxLen);
    }
}
