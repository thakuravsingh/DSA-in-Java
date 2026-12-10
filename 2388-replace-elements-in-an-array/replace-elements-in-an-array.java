class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++) map.put(nums[i],i);
        for(int [] ele : operations){
            int idx = map.get(ele[0]);
            nums[idx] = ele[1];
            map.put(nums[idx],idx);
        }
        return nums;
    }
}