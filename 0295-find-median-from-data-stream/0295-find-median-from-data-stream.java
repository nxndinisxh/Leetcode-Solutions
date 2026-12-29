class MedianFinder {
    PriorityQueue<Integer> leftMaxHeap;
    PriorityQueue<Integer> rightMinHeap;

    public MedianFinder() {
        leftMaxHeap = new PriorityQueue<>(Collections.reverseOrder());
        rightMinHeap = new PriorityQueue<>();
    }
    
    public void addNum(int num) {
        if(leftMaxHeap.size() == 0) {
            leftMaxHeap.add(num);
            return;
        }

        if(num <= leftMaxHeap.peek()) {
            leftMaxHeap.add(num);
        } else {
            rightMinHeap.add(num);
        }

        if(leftMaxHeap.size()-rightMinHeap.size() > 1) {
            int ele = leftMaxHeap.poll();
            rightMinHeap.add(ele);
        }

        if(rightMinHeap.size() > leftMaxHeap.size()) {
            int ele = rightMinHeap.poll();
            leftMaxHeap.add(ele);
        }
    }
    
    public double findMedian() {
        double median;

        if(leftMaxHeap.size() > rightMinHeap.size()) {
            median = leftMaxHeap.peek(); 
        } else {
            median = ((long) leftMaxHeap.peek() + rightMinHeap.peek())/2.0;
        }

        return median;
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */