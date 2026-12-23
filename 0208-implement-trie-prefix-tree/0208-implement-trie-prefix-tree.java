class Trie {
    public static class Node {
        Node[] children;
        boolean eow;

        public Node() {
            children = new Node[26];
            for(int i=0; i<26; i++) {
                children[i] = null;
            }
            eow = false;
        }
    }

    Node root;

    public Trie() {
        root = new Node();
    }
    
    public void insert(String word) {
        int n = word.length();
        Node curr = root;

        for(int i=0; i<n; i++) {
            if(curr.children[word.charAt(i) - 'a'] == null ) {
                curr.children[word.charAt(i) - 'a'] = new Node();
            }
            if(i == n-1) {
                curr.children[word.charAt(i)-'a'].eow = true;
            }
            curr = curr.children[word.charAt(i) - 'a'];
        }
    }
    
    public boolean search(String word) {        
        int n = word.length();
        Node curr = root;

        for(int i=0; i<n; i++) {
            int idx = word.charAt(i)-'a';

            if(curr.children[idx] == null) {
                return false;
            }
            if(i==n-1 && !curr.children[idx].eow) {
                return false;
            }
            curr = curr.children[idx];
        }

        return true;
    }
    
    public boolean startsWith(String prefix) {
        int n = prefix.length();
        Node curr = root;

        for(int i=0; i<n; i++) {
            int idx = prefix.charAt(i)-'a';

            if(curr.children[idx] == null) {
                return false;
            }
            curr = curr.children[idx];
        }

        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */