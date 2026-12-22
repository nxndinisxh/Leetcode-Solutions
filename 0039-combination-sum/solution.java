class Solution {
    public void f(int i, int[] candidates, int target, List<Integer> combSum, List
    <List<Integer>> ans) {
        if(target < 0) return;
        if(target == 0) {
            ans.add(new ArrayList<>(combSum));
            return;
        }

        if(i>= candidates.length) return;

        combSum.add(candidates[i]);
        f(i, candidates, target-candidates[i], combSum, ans);
        combSum.remove(combSum.size()-1);
        f(i+1, candidates, target, combSum, ans);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> combSum = new ArrayList<>();
        f(0, candidates, target, combSum, ans);

        return ans;
    }
}
