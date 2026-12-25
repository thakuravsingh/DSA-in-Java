class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums,k) - atMost(nums,k-1);
    }
    public int atMost(int[] nums, int k){
        int n = nums.length;
        int[] freq = new int[(int)1e5];
        int ans = 0;
        for(int i = 0, j = 0; j < n; j++){
            freq[nums[j]]++;
            if(freq[nums[j]] == 1) k--;
            while(k < 0){
                freq[nums[i]]--;
                if(freq[nums[i++]] == 0) k++;
            }
            ans += (j - i + 1);
        }
        return ans;
    }
}