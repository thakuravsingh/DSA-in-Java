class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int n = nums.length;
        boolean[] isFlipped = new boolean[(int)1e5+1];
        int curFlip = 0;
        int ans = 0;
        for(int i = 0; i < n; i++){
            if(i >= k && isFlipped[i-k]) curFlip--;
            if(nums[i] == 0 && curFlip % 2 == 0){
                if(i >= n - k + 1) return -1;
                curFlip++;
                isFlipped[i] = true;
                ans++;
            }
            else if(nums[i] == 1 && curFlip % 2 != 0){
                if(i >= n - k + 1) return -1;
                curFlip++;
                isFlipped[i] = true;
                ans++;
            }
        }
        return ans;
    }
}