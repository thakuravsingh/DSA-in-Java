class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefix = new long[n];
        prefix[0] = nums[0];
        for(int i = 1; i < n; i++) prefix[i] = prefix[i-1] + nums[i];
        int minIdx = -1;
        long minAvg = Long.MAX_VALUE;
        for(int i = 0; i < n; i++){
            long preAvg = prefix[i] / (i+1);
            long sufAvg = (i == n - 1) ? 0 : (prefix[n-1] - prefix[i]) / (n - i - 1);
            long avg = Math.abs(preAvg-sufAvg);
            if(minAvg > avg){
                minIdx = i;
                minAvg = avg;
            }
        }
        return minIdx;
    }
}