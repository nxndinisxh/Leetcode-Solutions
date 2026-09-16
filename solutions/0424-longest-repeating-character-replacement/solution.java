class Solution {
    public int max(int[] freq) {
        int m = Integer.MIN_VALUE;
        
        for(int i=0; i<26; i++) {
            m = Math.max(freq[i], m);
        }

        return m;
    }
    public int characterReplacement(String s, int k) {
        int left = 0;
        int maxLen = 0;
        int n = s.length();

        int[] freq = new int[26];
        int maxFreq = Integer.MIN_VALUE;

        for(int right=0; right<n; right++) {
            freq[s.charAt(right)-'A']++;
            maxFreq = Math.max(maxFreq, freq[s.charAt(right)-'A']);

            while((right-left+1 - maxFreq) > k) {
                freq[s.charAt(left++) - 'A']--;
            }

            maxLen = Math.max(right-left+1, maxLen);
        }

        return maxLen;
    }
}
