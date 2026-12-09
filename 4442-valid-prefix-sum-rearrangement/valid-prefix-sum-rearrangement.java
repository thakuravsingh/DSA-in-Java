class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        int n = nums.length;
        Arrays.sort(nums);
        int countUnique = 0;
        long sum = 0;
        for(int i = 0; i < n; i++){
            if(sum + nums[i] == k){
                if(i == n - 1) return new int[]{};
                else if(nums[i] == nums[n-1]){
                    if(nums[0] == nums[n-1]) return new int[]{};
                    swap(nums,0,n-1);
                }
                else swap(nums,i,n-1);
                break;
            }
            sum += nums[i];
        }
        return nums;
    }
    public void swap(int[] nums, int i, int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}