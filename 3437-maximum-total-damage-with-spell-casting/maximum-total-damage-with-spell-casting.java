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
    Pair[] nums;
    long[] dp;
    public long maximumTotalDamage(int[] power) {
        int n = power.length;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int ele : power) map.put(ele,map.getOrDefault(ele,0)+1);
        nums = new Pair[map.size()];
        int idx = 0;
        for(int key : map.keySet()){
            int val = map.get(key);
            nums[idx++] = new Pair(key,val);
        }
        Arrays.sort(nums);
        dp = new long[n+1];
        Arrays.fill(dp,-1);
        return getMaxDamage(0);
    }
    public long getMaxDamage(int i){
        int n = nums.length;
        if(i >= n) return 0;
        if(dp[i] != -1) return dp[i];
        long num = (long)nums[i].ele;
        int freq = nums[i].freq;
        int idx = i;
        while(idx < n && nums[i].ele + 2 >= nums[idx].ele) idx++;
        long pick = num * freq + getMaxDamage(idx);
        long skip = getMaxDamage(i+1);
        return dp[i] = Math.max(pick,skip);
    }
}