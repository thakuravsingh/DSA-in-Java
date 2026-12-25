class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer,Integer> prevOdd = new HashMap<>();
        prevOdd.put(0,-1);
        for(int i = 1; i < n; i++){
            if(nums[i-1] % 2 != 0) prevOdd.put(i,i-1);
            else{
                int prev = prevOdd.get(i-1);
                prevOdd.put(i,prev);
            }
        }
        if(nums[n-1] % 2 == 0) prevOdd.put(n,prevOdd.get(n-1));
        else prevOdd.put(n,n-1);
        int ans = 0;
        int i,j;
        for(i = 0, j= 0; j < n; j++){
            if(nums[j] % 2 != 0) k--;
            if(k < 0){
                while(k < 0) {
                    if (nums[i] % 2 != 0) k++;
                    i++;
                }
                int cur = ((i-1)-prevOdd.get(i-1)) * (j - prevOdd.get(j));
                ans += cur;
            }
        }
        if(k == 0){
            while(i < n && k == 0){
                if(nums[i] % 2 != 0) k++;
                i++;
            }
            int cur = ((i-1)-prevOdd.get(i-1)) * (j - prevOdd.get(j));
            ans += cur;
        }
        return ans;
    }
}