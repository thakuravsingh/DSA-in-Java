class Solution {
    public int rob(int[] nums) {
        int n = nums.length;
        // dp[i][0] : Maximum Non - adjacent sum[0..i] if I skip the ith element
        // dp[i][1] : Maximum Non - adjacent sum[0..i] if I pick the ith element
        int[][] dp = new int[n][2];
        dp[0][0] = 0;
        dp[0][1] = nums[0];
        for(int i = 1; i < n; i++){
            dp[i][0] = Math.max(dp[i-1][0],dp[i-1][1]);
            dp[i][1] = nums[i] + dp[i-1][0];
        }
        return Math.max(dp[n-1][0],dp[n-1][1]);
    }
}