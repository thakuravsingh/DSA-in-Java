class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        Deque<Integer> dq = new ArrayDeque<>();
        int[] ans = new int[n-k+1];
        int idx = 0;
        for(int j = 0; j < n; j++){
            while(!dq.isEmpty() && nums[dq.peekLast()] <= nums[j]) dq.removeLast();
            dq.addLast(j);
            while(!dq.isEmpty() && j - dq.peekFirst() >= k) dq.removeFirst();
            if(j + 1 >= k) ans[idx++] = nums[dq.peekFirst()];
        }
        return ans;
    }
}