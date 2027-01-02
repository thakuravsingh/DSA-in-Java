class Solution {
    // in cpp, We can easily solve this question using something like ordered set(because ordered set provide 
    // two main functionality that is helpful to solve this question, 1. keep element in sorted order, 2. fetch element by its index in O(1))
    // but in java no such data structure is available. so we need to implement it using modified Data structures

    PriorityQueue<Integer> minHeap;
    PriorityQueue<Integer> maxHeap;
    public double[] medianSlidingWindow(int[] nums, int k) {

        int n = nums.length;
        minHeap = new PriorityQueue<>();
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        // for first window
        for(int i = 0; i < k; i++) addNum(nums[i]);
        double[] ans = new double[n-k+1];
        int j = 0;
        ans[j++] = (k % 2 != 0) ? maxHeap.peek() : ((double)maxHeap.peek()+minHeap.peek())/2.0;

        // for next n-k windows
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i = k; i < n; i++){
            // put elements that need to be deleted that means out of window element (lazy deletion)
            map.put(nums[i-k],map.getOrDefault(nums[i-k],0)+1);
            
            // adding and rebalancing
            int counter = add(nums[i],nums[i-k]);

            // finally removing the elements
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

            // current window median
            ans[j++] = (k % 2 != 0) ? maxHeap.peek() : ((double)maxHeap.peek()+minHeap.peek())/2.0;
        }

        return ans;
    }

    public void addNum(int num) {
        if(maxHeap.isEmpty() || num <= maxHeap.peek()) maxHeap.add(num);
        else minHeap.add(num);
        while(minHeap.size() > maxHeap.size()) maxHeap.add(minHeap.remove());
        while(maxHeap.size()-minHeap.size() >= 2) minHeap.add(maxHeap.remove());
    }

    
    public int add(int cur, int prev) {
        int counter = 0;
        if(cur <= maxHeap.peek()){
            maxHeap.add(cur);
            counter++;
        }
        else{
            minHeap.add(cur);
            counter--;
        }
        if(prev <= maxHeap.peek()) counter--;
        else counter++;
        if(counter > 0) minHeap.add(maxHeap.remove());
        else if(counter < 0) maxHeap.add(minHeap.remove());
        return counter;
    }
}