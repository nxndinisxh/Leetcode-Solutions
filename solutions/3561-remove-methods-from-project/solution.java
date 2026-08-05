class Solution {
    public void dfs(int node, boolean[] vis, HashMap<Integer, List<Integer>> adj){
        if(vis[node]) return;

        vis[node] = true;

        for(int neighbor : adj.get(node)) {
            if(!vis[neighbor]) {
                dfs(neighbor, vis, adj);
            }
        }

        return;
    }

    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        HashMap<Integer, List<Integer>> adj = new HashMap<>();

        for(int i=0; i<n; i++) {
            adj.put(i, new ArrayList<>());
        }

        for(int[] invocation : invocations) {
            adj.get(invocation[0]).add(invocation[1]);
        }

        boolean[] vis = new boolean[n];

        dfs(k, vis, adj);

        for(int i=0; i<n; i++) {
            if(!vis[i]) {
                for(int ele:adj.get(i)) {
                    if(vis[ele]) {
                        List<Integer> ans2 = new ArrayList<>();
                        for(int j=0; j<n; j++) {
                            ans2.add(j);
                        }
                        return ans2;
                    }
                }
            }
        }


        List<Integer> ans = new ArrayList<>();
        for(int i=0; i<n; i++) {
            if(!vis[i]) ans.add(i);
        }

        return ans;
    }
}
