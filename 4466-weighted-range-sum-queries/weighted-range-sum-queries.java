class Solution {
    long[] st1;
    long[] st2;
    public List<Long> rangeWeightedSum(int[] nums, int[][] queries) {
        int n = nums.length;
        st1 = new long[4*n];
        st2 = new long[4*n];
        buildSt1(nums,0,0,n-1);
        buildSt2(nums,0,0,n-1);
        List<Long> ans = new ArrayList<>();
        for(int[] query : queries){
            int type = query[0];
            int a = query[1];
            int b = query[2];
            if(type == 1) update(0,0,n-1,a,b);
            else{
                ans.add(find(0,0,n-1,a,b));
            }
        }
        return ans;
    }
    public long find(int i, int lo, int hi, int l, int r){
        if(lo > r || hi < l) return 0;
        if(lo >= l && hi <= r) return st1[i] - (l * st2[i]);
        int mid = lo + (hi - lo) / 2;
        return find(2*i+1,lo,mid,l,r) + find(2*i+2,mid+1,hi,l,r);
    }
    public void update(int i, int lo, int hi, int idx, int val){
        if(lo == hi){
            st1[i] = (lo+1) * (long)val;
            st2[i] = val;
            return;
        }
        int mid = lo + (hi - lo) / 2;
        if(idx <= mid) update(2*i+1,lo,mid,idx,val);
        else update(2*i+2,mid+1,hi,idx,val);
        st1[i] = st1[2*i+1] + st1[2*i+2];
        st2[i] = st2[2*i+1] + st2[2*i+2];
    }
    public void buildSt1(int[] nums, int i, int lo, int hi){
        if(lo == hi){
            st1[i] = (lo+1) * (long)nums[lo];
            return;
        }
        int mid = lo + (hi - lo) / 2;
        buildSt1(nums,2*i+1,lo,mid);
        buildSt1(nums,2*i+2,mid+1,hi);
        st1[i] = st1[2*i+1] + st1[2*i+2];
    }
    public void buildSt2(int[] nums, int i, int lo, int hi){
        if(lo == hi){
            st2[i] = nums[lo];
            return;
        }
        int mid = lo + (hi - lo) / 2;
        buildSt2(nums,2*i+1,lo,mid);
        buildSt2(nums,2*i+2,mid+1,hi);
        st2[i] = st2[2*i+1] + st2[2*i+2];
    }
}