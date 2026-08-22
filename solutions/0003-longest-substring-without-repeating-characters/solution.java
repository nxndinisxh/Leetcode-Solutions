class Solution {
    public int lengthOfLongestSubstring(String s) {
        int longest = 0;

        Map<Character, Integer> map = new HashMap<>();
        int r=0, l=0;
        while(r<s.length()) {
            if(map.containsKey(s.charAt(r)) && map.get(s.charAt(r))>=l) {
                l = map.get(s.charAt(r)) + 1;
            } 
            map.put(s.charAt(r), r);
            r++;
            longest = Math.max(longest, (r-l));
        }

        return longest;
    }
} 
