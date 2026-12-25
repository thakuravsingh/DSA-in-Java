class Solution {
    public int maxScore(int[] nums, int m) {
        int n = nums.length;
        int sum = 0;
        for(int ele : nums) sum += ele;
        if(n == m) return sum;
        int k = n - m;
        int minSum = (int)1e9;
        int curSum = 0;
        int i,j;
        for(i = 0, j = 0; j < n; j++){
            curSum += nums[j];
            if(j - i + 1 == k){
                minSum = Math.min(minSum,curSum);
                curSum -= nums[i++];
            }
        }
        System.out.print(minSum);
        return sum - minSum;
    }
}