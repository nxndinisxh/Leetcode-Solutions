class Solution {
    public boolean f(int i, int j, int k, char[][] board, boolean[][] vis, String word) {
        int m = board.length;
        int n = board[0].length;

        if(i<0 || j<0 || i>=m || j>=n || board[i][j] != word.charAt(k) || vis[i][j]) 
            return false;

        if(k == word.length() - 1)
            return true;    

        vis[i][j] = true;

        boolean found = f(i-1, j, k+1, board, vis, word) || 
                        f(i, j-1, k+1, board, vis, word) ||
                        f(i+1, j, k+1, board, vis, word) ||
                        f(i, j+1, k+1, board, vis, word);
        
        vis[i][j] = false;
        
        return found;
    }

    public boolean exist(char[][] board, String word) {
        boolean[][] vis = new boolean[board.length][board[0].length];

        for(int i=0; i<board.length; i++) {
            for(int j=0; j<board[0].length; j++) {
                if(board[i][j] == word.charAt(0)) 
                    if(f(i, j, 0, board, vis, word))
                        return true;
            }
        }
        return false;
    }
}
