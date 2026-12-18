class Solution {
    long[] prefixCost;
    long[] prefixNums;
    long[] dp;
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        prefixCost = new long[n];
        prefixCost[0] = cost[0];
        for(int i = 1; i < n; i++) prefixCost[i] = prefixCost[i-1] + cost[i];
        prefixNums = new long[n];
        prefixNums[0] = nums[0];
        for(int i = 1; i < n; i++) prefixNums[i] = prefixNums[i-1] + nums[i];
        dp = new long[n+1];
        Arrays.fill(dp,-1);
        return getMin(0,k);
    }
    public long getMin(int l, int k){
        int n = prefixCost.length;
        if(l >= n) return 0;
        if(dp[l] != -1) return dp[l];
        long min = (long)1e15;
        for(int range = l; range < n; range++){
            long curSum = prefixNums[range];
            long curCost1 = (l > 0) ? prefixCost[range] - prefixCost[l-1] : prefixCost[range];
            long curCost2 = (l > 0) ? prefixCost[n-1] - prefixCost[l-1] : prefixCost[n-1];
            min = Math.min(min,(curSum*curCost1)+(k*curCost2)+getMin(range+1,k));
        }
        return dp[l] = min;
    }
}