class WordDictionary {
    WordDictionary[] children;
    boolean eow;

    public WordDictionary() {
        children = new WordDictionary[26];
        eow = false;
    }
    
    public void addWord(String word) {
        WordDictionary curr = this;
        int n = word.length();

        for(int i=0; i<n; i++) {
            int idx = word.charAt(i) - 'a';

            if(curr.children[idx] == null) {
                curr.children[idx] = new WordDictionary();
            }
            if(i == n-1) {
                curr.children[idx].eow = true;
            }

            curr = curr.children[idx];
        }
    }
    
    public boolean searchUntil(WordDictionary curr, String word) {
        int n = word.length();

        for(int i=0; i<n; i++) {
            char ch = word.charAt(i);
            if(ch == '.') {
                for(int j=0; j<26; j++) {
                    if(curr.children[j] != null) {
                        if(searchUntil(curr.children[j], word.substring(i+1, n)))
                            return true;
                    }
                }
                return false;
            }

            int idx = ch - 'a';

            if(curr.children[idx] == null) {
                return false;
            }

            curr = curr.children[idx];
        }   

        return curr.eow;
    }

    public boolean search(String word) {
        WordDictionary curr = this;

        return searchUntil(curr, word);
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */