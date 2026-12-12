class Solution {
    public boolean isPalindrome(String s, int i, int j, boolean[][] memset) {
        if(i>=j) 
            return true;

        if(memset[i][j]) 
            return true;
        
        if(s.charAt(i) == s.charAt(j)) {
            memset[i][j] = isPalindrome(s, i+1, j-1, memset);
            return memset[i][j];
        } else
            return false;
    }

    public int countSubstrings(String s) {
        int n = s.length();
        int count = 0;
        boolean[][] memset = new boolean[n][n];

        for(int i=0; i<n; i++) {
            for(int j=i; j<n; j++) {
                if(isPalindrome(s, i, j, memset))
                    count++;
            }
        }

        return count;
    }
}
