class Solution {
    public int numSubarraysWithSum(int[] nums, int k) {
        if(k == 0) return atMost(nums,0);
        return atMost(nums,k) - atMost(nums,k-1);
    }
    public int atMost(int[] nums, int k){
        int n = nums.length;
        int ans = 0;
        int sum = 0;
        for(int i = 0, j = 0; j < n; j++){
            sum += nums[j];
            while(i < n && sum > k){
                sum -= nums[i++];
            }
            ans += (j - i + 1);
        }
        return ans;
    }
}