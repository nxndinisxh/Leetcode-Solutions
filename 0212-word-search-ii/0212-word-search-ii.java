class Solution {
    class Node {
        Node[] children;
        boolean eow;
        String word;
        public Node() {
            children = new Node[26];
            eow = false;
            word = "";
        }

        public void addWord(String word) {
            int n = word.length();
            Node curr = this;

            for(int i=0; i<n; i++) {
                int idx = word.charAt(i) - 'a';

                if(curr.children[idx] == null) {
                    curr.children[idx] = new Node();
                }
                if(i==n-1) {
                    curr.children[idx].eow = true;
                    curr.children[idx].word = word;
                }
                curr = curr.children[idx];
            }
        }
    }

    
    List<String> result = new ArrayList<>();

    public List<String> findWords(char[][] board, String[] words) {
        int m = board.length;
        int n = board[0].length;

        Node root = new Node();
        for(int i=0; i<words.length; i++) {
            root.addWord(words[i]);
        }

        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {    
                Node curr = root;

                int idx = board[i][j] - 'a';

                if(curr.children[idx] != null) {
                    dfs(board, i, j, curr);
                }
            }
        }

        return result;
    }

    int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public void dfs(char[][] board, int i, int j,  Node curr) {
        int m = board.length;
        int n = board[0].length;

        if(i>= m || j>=n || i<0 || j<0) {
            return;
        }

        int idx = board[i][j] - 'a';

        if(board[i][j] == '$' || curr.children[idx] == null) {
            return;
        } 
        curr = curr.children[idx]; 
        
        if(curr.eow == true) {
            result.add(curr.word);
            curr.eow = false;
        }

        char temp = board[i][j];
        board[i][j] = '$';

        for(int[] dir : directions) {
            int new_i = dir[0] + i;
            int new_j = dir[1] + j;

            dfs(board, new_i, new_j, curr);
        }

        board[i][j] = temp;
    }
}