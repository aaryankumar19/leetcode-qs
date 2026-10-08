class Solution {
    public int findKthLargest(int[] nums, int k) {
        // max heap
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // maintain size k
        for(int n:nums){
            pq.offer(n);

            if(pq.size()>k){
                pq.poll();
            }
        }

        return pq.peek();
    }
}