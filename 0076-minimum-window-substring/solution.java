class Solution {
    public String minWindow(String s, String t) {
        int m = s.length();
        int n = t.length();

        if(n>m) return "";

        HashMap<Character, Integer> map = new HashMap<>();

        for(int k=0; k<n; k++) {
            map.put(t.charAt(k), map.getOrDefault(t.charAt(k), 0)+1);
        }

        int i=0, j=0;
        int window = Integer.MAX_VALUE;
        int start_i = 0;

        int countsReq = t.length();

        while(j<m) {
            char ch = s.charAt(j);

            if(map.getOrDefault(ch, 0) > 0) 
                countsReq--;

            map.put(ch, map.getOrDefault(ch, 0)-1);

            while(countsReq == 0) {
                int currentWinSize = j-i+1;
                if(currentWinSize < window) {
                    window = currentWinSize;
                    start_i = i;
                }

                map.put(s.charAt(i), map.get(s.charAt(i))+1);

                if(map.get(s.charAt(i))>0) {
                    countsReq++;
                }

                i++;
            }

            j++;
        }

        return window == Integer.MAX_VALUE ? "" : s.substring(start_i, start_i+window);
    }
}
