class MedianFinder {
    PriorityQueue<Integer> minHeap;
    PriorityQueue<Integer> maxHeap;
    public MedianFinder() {
        minHeap = new PriorityQueue<>();
        maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    }

    public void addNum(int num) {
        if(maxHeap.isEmpty() || num <= maxHeap.peek()) maxHeap.add(num);
        else minHeap.add(num);
        while(minHeap.size() > maxHeap.size()) maxHeap.add(minHeap.remove());
        while(maxHeap.size()-minHeap.size() >= 2) minHeap.add(maxHeap.remove());
    }

    public double findMedian() {
        int totSize = minHeap.size() + maxHeap.size();
        if(totSize % 2 != 0) return maxHeap.peek()/1.0;
        else return (maxHeap.peek()+minHeap.peek())/2.0;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */