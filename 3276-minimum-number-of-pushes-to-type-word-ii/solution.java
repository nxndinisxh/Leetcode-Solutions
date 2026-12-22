class Solution {
    public int minimumPushes(String word) {
        int[] freq = new int[26];

        for(int i=0; i<word.length(); i++) {
            char c = word.charAt(i);
            freq[c-'a']++;
        }

        Arrays.sort(freq);

        int cost=0, totalCost=0;
        int assigned=0;

        for(int i=25; i>=0; i--) {
            if(freq[i]==0) break;
            cost = (assigned++/8) + 1;
            totalCost += cost*freq[i];
        }
        return totalCost;
    }
}
