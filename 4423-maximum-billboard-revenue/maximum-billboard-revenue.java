class Solution {
    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
        int n = positions.length;
        // prefix[i] : max revenue we can generate till index i
        // max(prefix[i-1], revenue[i] + prefix[j]) where j is the latest city which is at least gap distance apart from city i
        long[] prefix = new long[n];

        // suffix[i] : max revenue we can generate from i to n - 1
        // max(suffix[i+1], revenue[i] + suffix[j]) where j is the earliest city which is at least gap distance apart from city i
        long[] suffix = new long[n];

        prefix[0] = revenue[0];
        for(int i = 1; i < n; i++){
            int j = fxn1(positions,0,i-1,gap,i);
            long prev = (j != -1) ? prefix[j] : 0;
            prefix[i] = Math.max(prefix[i-1],revenue[i]+prev);
        }
        
        suffix[n-1] = revenue[n-1];
        for(int i = n - 2; i >= 0; i--){
            int j = fxn2(positions,i+1,n-1,gap,i);
            long next = (j != -1) ? suffix[j] : 0;
            suffix[i] = Math.max(suffix[i+1],revenue[i]+next);
        }
        
        long ans = Long.MIN_VALUE;
        long mul = boost;
        for(int i = 0; i < n; i++){
            int j = fxn1(positions,0,i-1,2*gap,i);
            long prev = (j != -1) ? prefix[j] : 0;
            j = fxn2(positions,i+1,n-1,2*gap,i);
            long next = (j != -1) ? suffix[j] : 0;
            ans = Math.max(ans,prev+next+mul*revenue[i]);
        }
        return Math.max(ans,prefix[n-1]);
    }
    public int fxn1(int[] nums, int lo, int hi, int gap, int i){
        int ans = -1;
        while(lo <= hi){
            int mid = lo + (hi - lo) / 2;
            if(nums[i] - nums[mid] >= gap){
                ans = mid;
                lo = mid + 1;
            }
            else hi = mid - 1;
        }
        return ans;
    }
    public int fxn2(int[] nums, int lo, int hi, int gap, int i){
        int ans = -1;
        while(lo <= hi){
            int mid = lo + (hi - lo) / 2;
            if(nums[mid] - nums[i] >= gap){
                ans = mid;
                hi = mid - 1;
            }
            else lo = mid + 1;
        }
        return ans;
    }
}