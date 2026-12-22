class Solution {
    public boolean isPalindrome(String s) {
        String cleanedString = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        boolean flag = true;
        int n = cleanedString.length();
        for(int i = 0; i<n/2; i++) {
            if(cleanedString.charAt(i) != cleanedString.charAt(n-i-1))
                flag = false;
        }
        return flag;
    }
}
