class Solution {
    public String mergeAlternately(String word1, String word2) {
        int i=0, j=0;
        StringBuilder outWord = new StringBuilder();
        while(i<word1.length() && j<word2.length()) {
            outWord.append(word1.charAt(i++));
            outWord.append(word2.charAt(j++));
        }
        while(i<word1.length()) 
            outWord.append(word1.charAt(i++));
        while(j<word2.length()) 
            outWord.append(word2.charAt(j++));

        String result = outWord.toString();
        return result;
    }
}
