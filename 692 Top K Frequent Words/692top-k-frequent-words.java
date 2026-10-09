class Solution {
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        // PriorityQueue<String> pq = new PriorityQueue<>(
        //     (a,b) -> Integer.compare(map.get(a), map.get(b))
        // );

        // this is the queue gpt provided me for lexicographical order
        PriorityQueue<String> pq = new PriorityQueue<>(
            (a, b) -> {
                if (map.get(a).equals(map.get(b))) {
                    return b.compareTo(a); // Reverse lexicographical order
                }
                return Integer.compare(map.get(a), map.get(b));
            }
        );

        for(int i=0;i<words.length;i++){
            map.put(words[i], map.getOrDefault(words[i],0)+1);
        }

        for(String s: map.keySet()){
            pq.offer(s);

            if(pq.size()>k){
                pq.poll();
            }
        }

        List<String> list = new ArrayList<>();
        while(!pq.isEmpty()){
            list.add(pq.poll());
        }

        Collections.reverse(list);

        return list;

    }
}