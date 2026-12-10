class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        int[] freq = new int[26];

        for(String s:strs) {
            for(int i=0; i<s.length(); i++) {
                freq[s.charAt(i)-'a']++;
            }

            StringBuilder sb = new StringBuilder();
            for(int i=0; i<26; i++) {
                while(freq[i]>0) {
                    sb.append((char) ('a' + i));
                    freq[i]--;
                }
            }

            String temp = sb.toString();
            map.computeIfAbsent(temp, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(map.values());
    }
}
