class Solution {
    public int findCenter(int[][] edges) {
        int a = edges[0][0];
        int b = edges[0][1];

        for(int i=1; i<edges.length; i++) {
            if(edges[i][0] == a){
                return a;
            } else if(edges[i][1] == b){
                return b;
            }
        }

        return a;
    }
}