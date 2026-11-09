class Solution {
    public long pickGifts(int[] gifts, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(gifts[b], gifts[a])
        );

        for(int i=0;i<gifts.length;i++){
            pq.offer(i);
        }

        while(k>0){
            int index = pq.poll();

            gifts[index] = (int)Math.sqrt(gifts[index]);

            pq.offer(index);

            k--;
        }

        long res = 0;
        for(int n: gifts){
            res+=n;
        }

        return res;
    }
}