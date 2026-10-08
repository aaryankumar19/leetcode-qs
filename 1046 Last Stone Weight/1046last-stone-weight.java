class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(int n: stones){
            pq.offer(n);
        }

        while(pq.size()>1){
            pq.offer(pq.poll()-pq.poll());
        }

        return pq.peek();
    }
}