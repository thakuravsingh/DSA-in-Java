class Solution {
    public double[] medianSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for(int i = 0; i < k; i++){
            int num = nums[i];
            if(maxHeap.isEmpty() || num <= maxHeap.peek()) maxHeap.add(num);
            else minHeap.add(num);
            while(minHeap.size() > maxHeap.size()) maxHeap.add(minHeap.remove());
            while(maxHeap.size()-minHeap.size() >= 2) minHeap.add(maxHeap.remove());
        }
        double[] ans = new double[n-k+1];
        HashMap<Integer,Integer> map = new HashMap<>();
        int j = 0;
        ans[j++] = (k % 2 != 0) ? maxHeap.peek() : ((double)maxHeap.peek()+minHeap.peek())/2.0;
        for(int i = k; i < n; i++){
            map.put(nums[i-k],map.getOrDefault(nums[i-k],0)+1);
            int counter = 0;
            if(nums[i] <= maxHeap.peek()){
                maxHeap.add(nums[i]);
                counter++;
            }
            else{
                minHeap.add(nums[i]);
                counter--;
            }
            if(nums[i-k] <= maxHeap.peek()) counter--;
            else counter++;
            if(counter > 0) minHeap.add(maxHeap.remove());
            else if(counter < 0) maxHeap.add(minHeap.remove());
            while(!maxHeap.isEmpty() && map.getOrDefault(maxHeap.peek(),0) > 0) {
                int ele = maxHeap.peek();
                map.put(ele,map.get(ele)-1);
                maxHeap.remove();
            }
            while(!minHeap.isEmpty() && map.getOrDefault(minHeap.peek(),0) > 0) {
                int ele = minHeap.peek();
                map.put(ele,map.get(ele)-1);
                minHeap.remove();
            }
            ans[j++] = (k % 2 != 0) ? maxHeap.peek() : ((double)maxHeap.peek()+minHeap.peek())/2.0;
        }
        return ans;
    }
}