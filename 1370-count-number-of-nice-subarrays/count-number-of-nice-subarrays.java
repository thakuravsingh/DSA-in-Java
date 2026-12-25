class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer,Integer> oddCount  = new HashMap<>();
        oddCount.put(0,1);
        int count = 0;
        for(int i = 0; i < n; i++){
            if(nums[i] % 2 == 0) {
                oddCount.put(count, oddCount.get(count) + 1);
            }
            else{
                count++;
                oddCount.put(count,1);
            }
        }
        int ans = 0;
        count = 0;
        for(int i = 0; i < n; i++){
            if(nums[i] % 2 != 0) count++;
            if(oddCount.containsKey(count-k)){
                ans += oddCount.get(count-k);
            }
        }
        return ans;
    }
}