class Solution {
    public long subArrayRanges(int[] nums) {
        // This is bruteforce, I need to optimise it
        int n = nums.length;
        long sum = 0;
        for(int i = 1; i < n; i++){
            long max = nums[i];
            long min = nums[i];
            for(int j = i - 1; j >= 0; j--){
                max = Math.max(max,(long)nums[j]);
                min = Math.min(min,(long)nums[j]);
                sum += (max-min);
            }
        }
        return sum;
    }
}