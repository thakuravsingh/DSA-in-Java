class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int n = nums.length;
        int prevNiceSubarrays = 0;
        int ans = 0;
        for(int i = 0, j = 0; j < n; j++){
            if(nums[j] % 2 != 0) {
                k--;
                prevNiceSubarrays = 0;
            }
            while(k == 0){
                if(nums[i] % 2 != 0) k++;
                prevNiceSubarrays++;
                i++;
            }
            ans += prevNiceSubarrays;
        }
        return ans;
    }
}