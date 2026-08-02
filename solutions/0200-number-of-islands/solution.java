class Solution {
    public void bfs(int r, int c, boolean[][] vis, char[][] grid) {
        vis[r][c] = true;
        int ro = grid.length;
        int col = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        
        q.add(new int[]{r, c});

        while(!q.isEmpty()) {
            int row = q.peek()[0];
            int column = q.peek()[1];
            q.remove();

            int[] drow = {-1, 0, 1, 0};
            int[] dcol = {0, 1, 0, -1};

            for(int i=0; i<4; i++) {
                int newro = row + drow[i];
                int newcol = column + dcol[i];

                if(newro>=0 && newcol>=0 && newro<ro && newcol<col && !vis[newro][newcol] && grid[newro][newcol] == '1') {
                    vis[newro][newcol] = true;
                    q.add(new int[]{newro, newcol});
                }
            
            }
        }
    }

    public void dfs(int ro, int co, char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        if(ro<0 || ro>=n || co<0 || co>=m || grid[ro][co] != '1') {
            return;
        }

        grid[ro][co] = '0';
        dfs(ro-1, co, grid);
        dfs(ro, co+1, grid);
        dfs(ro+1, co, grid);
        dfs(ro, co-1, grid);
    }

    public int numIslands(char[][] grid) {
        int ro = grid.length;
        int col = grid[0].length;    
        // boolean[][] vis = new boolean[ro][col];

        int cnt=0;
        for(int i=0; i<ro; i++) {
            for(int j=0; j<col; j++) {
                if(grid[i][j] == '1') {
                    cnt++;
                    dfs(i, j, grid);
                }
            }
        }

        return cnt;
    }
}
