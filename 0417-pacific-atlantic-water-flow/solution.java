class Solution {
    int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public void DFS(int[][] heights, int i, int j, int prevCellVal, boolean[][] visited) {
        if(i < 0 || i >= heights.length || j<0 || j>= heights[0].length) {
            return;
        }

        if(heights[i][j] < prevCellVal || visited[i][j]) return;

        visited[i][j] = true;

        for(int[] dir : directions) {
            int i_ = i + dir[0];
            int j_ = j + dir[1];

            DFS(heights, i_, j_, heights[i][j], visited);
        }


    }

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m = heights.length;
        int n = heights[0].length;

        List<List<Integer>> result = new ArrayList<>();
        boolean[][] pacificVis = new boolean[m][n];
        boolean[][] atlanticVis = new boolean[m][n];

        for(int j=0;j<n;j++) {
            DFS(heights, 0, j, Integer.MIN_VALUE, pacificVis);
            DFS(heights, m-1, j, Integer.MIN_VALUE, atlanticVis);
        }

        for(int i=0; i<m; i++) {
            DFS(heights, i, 0, Integer.MIN_VALUE, pacificVis);
            DFS(heights, i, n-1, Integer.MIN_VALUE, atlanticVis);
        }

        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                if(pacificVis[i][j] && atlanticVis[i][j]) {
                    result.add(new ArrayList<>(List.of(i, j)));
                }
            }
        }

        return result;
    }
}
