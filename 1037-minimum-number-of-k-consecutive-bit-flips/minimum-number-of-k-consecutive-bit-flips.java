class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int n = nums.length;
        int curFlip = 0;
        int ans = 0;
        for(int i = 0; i < n; i++){
            if(i >= k && nums[i-k] == -1) curFlip--;
            if(nums[i] == curFlip % 2){
                if(i >= n - k + 1) return -1;
                curFlip++;
                nums[i] = -1;
                ans++;
            }
        }
        return ans;
    }
}