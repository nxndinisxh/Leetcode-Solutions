class MedianFinder {
    PriorityQueue<Integer> leftMaxHeap;
    PriorityQueue<Integer> rightMinHeap;
    int leftSize;
    int rightSize;

    public MedianFinder() {
        leftMaxHeap = new PriorityQueue<>(Collections.reverseOrder());
        rightMinHeap = new PriorityQueue<>();
        leftSize = 0;
        rightSize = 0;
    }
    
    public void addNum(int num) {
        if(leftSize == 0) {
            leftMaxHeap.add(num);
            leftSize++;
            return;
        }

        if(num <= leftMaxHeap.peek()) {
            leftMaxHeap.add(num);
            leftSize++;
        } else {
            rightMinHeap.add(num);
            rightSize++;
        }

        while(leftSize-rightSize > 1) {
            int ele = leftMaxHeap.poll();
            rightMinHeap.add(ele);
            leftSize--;
            rightSize++;
        }

        while(rightSize > leftSize) {
            int ele = rightMinHeap.poll();
            leftMaxHeap.add(ele);
            leftSize++;
            rightSize--;
        }
    }
    
    public double findMedian() {
        double median;

        if(leftSize > rightSize) {
            median = leftMaxHeap.peek(); 
        } else {
            median = (leftMaxHeap.peek() + rightMinHeap.peek())/2.0;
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