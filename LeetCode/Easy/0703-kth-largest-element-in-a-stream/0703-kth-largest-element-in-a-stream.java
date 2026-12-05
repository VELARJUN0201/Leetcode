class KthLargest {
    int k, size;
    PriorityQueue<Integer> minHeap;


    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.size = 0;
        this.minHeap = new PriorityQueue<>(k);


        for (int num : nums)
            add(num);
    }


    public int add(int val) {
        this.minHeap.add(val);
        this.size++;


        if (this.size > this.k)
            this.minHeap.poll();


        return this.minHeap.peek();
    }
}
