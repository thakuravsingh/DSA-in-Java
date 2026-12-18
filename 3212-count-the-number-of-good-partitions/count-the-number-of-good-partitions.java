class Solution {
    int mod = (int)1e9+7;
    public int numberOfGoodPartitions(int[] nums) {
        int n = nums.length;
        HashMap<Integer,Integer> first = new HashMap<>();
        HashMap<Integer,Integer> last = new HashMap<>();
        for(int i = 0; i < n; i++){
            if(!first.containsKey(nums[i])) first.put(nums[i],i);
            last.put(nums[i],i);
        }
        int lst = -1;
        int ans = 1;
        for(int i = 0; i < n - 1; i++){
            lst = Math.max(last.get(nums[i]),lst);
            if(lst != i) continue;
            else ans = (2 * ans)%mod;
        }
        return ans;
    }
}