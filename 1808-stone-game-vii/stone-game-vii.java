class Solution {
    public int stoneGameVII(int[] nums) {
        int n = nums.length;
        HashMap<Integer,Integer> prefix = new HashMap<>();
        int sum = 0;
        prefix.put(-1,0);
        for(int i = 0; i < n; i++){
            sum += nums[i];
            prefix.put(i,sum);
        }
        // dp[i][j] = what is the max score difference if the available array is [i....j]
        // if current player chooses i then op1 = sum of all remaining stone - dp[i + 1][j]
        // and if he/she picks j then op2 = sum of all remaining stone - dp[i][j-1]
        int[][] dp = new int[n][n];
        // base cases
        for(int i = 0; i < n; i++) {
            dp[i][i] = 0;
            if(i != n - 1) dp[i][i+1] = Math.max(nums[i],nums[i+1]);
        }
        for(int gap = 2; gap < n; gap++){
            for(int i = 0; i + gap < n; i++){
                int j = i + gap;
                // chooses i
                int op1 = prefix.get(j)-prefix.get(i)-dp[i+1][j];
                // chooses j
                int op2 = prefix.get(j-1)-prefix.get(i-1)-dp[i][j-1];
                dp[i][j] = Math.max(op1,op2);
            }
        }
        return dp[0][n-1];
    }
}