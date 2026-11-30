class Solution {
    public long minCost(int[] nums) {
        int n = nums.length;
        long ans = Long.MAX_VALUE;
        for(int i = 1; i < n - 1;){
            int k = i;
            while(k >= 0 && nums[k] == nums[i]) k--;
            long pre = (long)nums[i] * (k+1);
            int j = i;
            while(j < n && nums[j] == nums[i]) j++;
            long suff = (long)nums[i] * (n - (j-1) - 1);
            ans = Math.min(ans,pre+suff);
            i = j;
        }
        return ans;
    }
}