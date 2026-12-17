class Solution {
    static class Pair implements Comparable<Pair> {
        int i;
        int j;
        int val;
        Pair(int i, int j, int val) {
            this.i = i;
            this.j = j;
            this.val = val;
        }
        public int compareTo(Pair temp) {
            return Integer.compare(this.val, temp.val);
        }
    }
    public int[] smallestRange(List<List<Integer>> nums) {
        int k = nums.size();
        PriorityQueue<Pair> minHeap = new PriorityQueue<>();
        PriorityQueue<Pair> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        int[] ans = new int[2];
        int mn = Integer.MAX_VALUE;
        int mx = Integer.MIN_VALUE;
        for(int i = 0; i < k; i++) {
            int num = nums.get(i).get(0);
            mn = Math.min(mn, num);
            mx = Math.max(mx, num);
            minHeap.add(new Pair(i,0,num));
            maxHeap.add(new Pair(i,0,num));
        }
        ans[0] = mn;
        ans[1] = mx;
        while(true) {
            Pair front = minHeap.remove();
            int row = front.i;
            int col = front.j;
            if (col + 1 >= nums.get(row).size()) break;
            int next = nums.get(row).get(col + 1);
            if (maxHeap.peek().i == row && maxHeap.peek().j == col) maxHeap.remove();
            Pair p = new Pair(row, col + 1, next);
            minHeap.add(p);
            maxHeap.add(p);
            int currMin = minHeap.peek().val;
            int currMax = maxHeap.peek().val;
            if (currMax - currMin < ans[1] - ans[0]) {
                ans[0] = currMin;
                ans[1] = currMax;
            }
        }
        return ans;
    }
}