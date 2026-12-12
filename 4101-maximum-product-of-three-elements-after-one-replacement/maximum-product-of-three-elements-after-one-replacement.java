class Solution {
    long inf = (long)1e5;
    public long maxProduct(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        long start = (long)nums[0] * (long)nums[1];
        long end = (long)nums[n-1] * (long)nums[n-2];
        long between = (long)nums[0] * (long)nums[n-1];
        long ans = Math.max(between*(-inf), start*inf);
        ans = Math.max(ans,end*inf);
        return ans;
    }
}