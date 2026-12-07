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
            int j;
            for(j = i - 1; j >= 0; j--){
                if(nums[j].ele + 2 < nums[i].ele) break;
            }
            long pick = num * freq;
            if(j >= 0) pick += dp[j];
            long skip = dp[i-1];
            dp[i] = Math.max(pick,skip);
        }
        return dp[nums.length-1];
    }
}