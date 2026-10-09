class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int n:nums){
            map.put(n, map.getOrDefault(n, 0)+1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(map.get(a), map.get(b))
        );

        // This is the way to access all the keys.
        // Maybe I should revise this language again
        for(int n: map.keySet()){
            pq.add(n);
            if(pq.size()>k){
                pq.poll();
            }
        }

        int[] arr = new int[k];
        for(int i=0;i<k;i++){
            arr[i] = pq.poll();
        }

        return arr;
    }
}