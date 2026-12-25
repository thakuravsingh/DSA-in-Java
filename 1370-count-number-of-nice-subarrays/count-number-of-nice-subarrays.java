class Solution {
    // There are many approaches for this is question and this one is the most interesting one...
    // other approaches -->
    // 1. Use hashmap to store previous odd index for every index i, and add combinations that is ans += (left * right);
    // 2. Use hashmap to store oddcounts and their freuency and proceed exactly like subarray sum equals k
    // 3. Use variable count and prevNiceSubarrays to proceed with sliding window
    // 4. You can also use queue 
    public int numberOfSubarrays(int[] nums, int k) {
        return atMost(nums,k) - atMost(nums,k-1);
    }
    public int atMost(int[] nums, int k){
        int n = nums.length;
        int ans = 0;
        for(int i = 0, j = 0; j < n; j++){
            if(nums[j] % 2 != 0) k--;
            while(k < 0){
                if(nums[i] % 2 != 0) k++;
                i++;
            }
            ans += (j - i + 1);
        }
        return ans;
    }
}