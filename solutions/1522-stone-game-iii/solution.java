class Solution {
    public int solve(int i, int[] stoneValue, int[] dp) {
        if(stoneValue.length == 0) return 0;
        if(dp[i] != -1) return dp[i];
        
        int diff = Integer.MIN_VALUE;

        if(stoneValue.length <= i) 
        return 0; 
        
        diff = Math.max(diff, stoneValue[i] - solve(i+1, stoneValue, dp));

        if(i+1<stoneValue.length)
            diff = Math.max(diff, stoneValue[i] + stoneValue[i+1] - solve(i+2, stoneValue, dp));
        
        if(i+2 < stoneValue.length)
            diff = Math.max(diff, stoneValue[i] + stoneValue[i+1] + stoneValue[i+2] - solve(i+3, stoneValue, dp));
            
        dp[i] = diff;
        return diff;
    }
    public String stoneGameIII(int[] stoneValue) {
        int[] dp = new int[stoneValue.length+1];
        Arrays.fill(dp, -1);
        
        int diff = solve(0, stoneValue, dp);

        if(diff > 0) return "Alice";
        else if(diff < 0) return "Bob";
        else return "Tie";
    }
}
