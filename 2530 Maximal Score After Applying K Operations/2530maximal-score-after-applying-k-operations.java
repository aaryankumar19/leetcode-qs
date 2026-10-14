class Solution {
    public long maxKelements(int[] nums, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            Collections.reverseOrder()
        );
        
        for(int n:nums){
            pq.offer(n);
        }

        long score=0;
        for(int i=0;i<k;i++){
            int num = pq.poll();
            score+=num;
            pq.offer((int)Math.ceil((double)num/3));
        }

        return score;
    }
}