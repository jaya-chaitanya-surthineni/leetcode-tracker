class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        // int[] dp = new int[n];
        // dp[0] = cost[0];
        // dp[1] = cost[1];
        // for (int i = 2; i < n; i++) {
        //     dp[i] = cost[i] + Math.min(dp[i - 1], dp[i - 2]);
        // }
        // return Math.min(dp[n - 1], dp[n - 2]);
        int a=cost[0],b=cost[1];
        for(int i=2;i<n;i++){
            int res=cost[i]+Math.min(a,b);
            a=b;
            b=res;
        }
        return Math.min(a,b);
    }
}