class Solution {

    public boolean dfsCheck(int node, HashMap<Integer, List<Integer>> pre, boolean vis[], boolean path[]) {
        if(path[node]) 
            return true;

        if(vis[node])
            return false;

        vis[node] = true;
        path[node] = true;

        for(int neighbor : pre.get(node)) {
            if(dfsCheck(neighbor, pre, vis, path))
                return true;
        }

        path[node] = false;
        return false;

    }

    public boolean canFinish(int numCourses, int[][] prerequisites) {
        boolean[] vis = new boolean[numCourses];
        Deque<Integer> st = new ArrayDeque<>();
        boolean[] path = new boolean[numCourses];

        HashMap<Integer, List<Integer>> pre = new HashMap<>();
        for(int i=0; i<numCourses; i++) {
            pre.putIfAbsent(i, new ArrayList<>());
        }

        for(int i=0; i<prerequisites.length; i++) {
            int course = prerequisites[i][0];
            int prereq = prerequisites[i][1];

            pre.get(course).add(prereq);
        }

        for(int i=0; i<numCourses; i++) {
            if(!vis[i]) {
                if(dfsCheck(i, pre, vis, path))
                    return false;

            }
        }
        return true;
    }
}
