class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        int up = 0;
        int down = matrix.length;
        int left = 0;
        int right = matrix[0].length;

        List<Integer> list = new ArrayList<>();

        while(left<right && up<down) {
            for(int i = left; i<right; i++) 
                list.add(matrix[up][i]);
            up++;

            for(int i=up; i<down; i++)
                list.add(matrix[i][right-1]);
            right--;

            if(up<down) {
                for(int i=right-1; i>=left; i--)
                    list.add(matrix[down-1][i]);
                down--;
            }

            if(left<right) {
                for(int i=down-1; i>=up; i--)
                    list.add(matrix[i][left]);
                left++;
            }
        }

        return list;
    }
}
