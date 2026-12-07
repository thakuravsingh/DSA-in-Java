class Solution {
    class Pair implements Comparable<Pair>{
        int ele;
        int freq;
        Pair(int ele, int freq){
            this.ele = ele;
            this.freq = freq;
        }
        public int compareTo(Pair temp){
            return Integer.compare(this.ele,temp.ele);
        }
    }
    public long maximumTotalDamage(int[] power) {
        int n = power.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int ele : power) map.put(ele,map.getOrDefault(ele,0)+1);
        Pair[] nums = new Pair[map.size()];
        int idx = 0;
        for(int key : map.keySet()){
            int val = map.get(key);
            nums[idx++] = new Pair(key,val);
        }
        Arrays.sort(nums);
        long[] dp = new long[nums.length];

        // dp[i] = maximum damage till i(of pair array)
        dp[0] = (long)nums[0].ele * nums[0].freq;
        // transition
        for(int i = 1; i < nums.length; i++){
            long num = nums[i].ele;
            int freq = nums[i].freq;
            int j = fxn(nums,0,i-1,nums[i].ele);
            long pick = num * freq;
            if(j >= 0) pick += dp[j];
            long skip = dp[i-1];
            dp[i] = Math.max(pick,skip);
        }
        return dp[nums.length-1];
    }
    public int fxn(Pair[] nums, int lo, int hi, int toExclude){
        int ans = -1;
        while(lo <= hi){
            int mid = lo + (hi - lo) / 2;
            if(nums[mid].ele + 2 < toExclude){
                ans = mid;
                lo = mid + 1; 
            }
            else hi = mid - 1;
        }
        return ans;
    }
}