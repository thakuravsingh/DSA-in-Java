class Solution {
    public int minKBitFlips(int[] nums, int k) {
        int n = nums.length;
        Queue<Integer> q = new ArrayDeque<>();
        int ans = 0;
        int curFlip = 0;
        for(int i = 0; i < n; i++){
            if(i >= k) {
                if(q.peek() == 1) curFlip--;
                q.remove();
            }
            if(nums[i] == curFlip % 2){
                if(i >= n - k + 1) return -1;
                q.add(1);
                curFlip++;
                ans++;
            }
            else q.add(0);
        }
        return ans;
    }
}