class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for(Character c: tasks){
            freq[c-'A']++;
        }

        // building max heap here
        for(int i=0; i<26; i++){
            if(freq[i]>0){
                pq.offer(freq[i]);
            }
        }

        int time=0;
        while(!pq.isEmpty()){
            int cycle = n+1;
            List<Integer> store = new ArrayList<>();
            int taskCount=0;

            while(cycle-- >0 && !pq.isEmpty()){
                int currentFreq = pq.poll();
                if(currentFreq > 1){
                    store.add(currentFreq-1);
                }
                taskCount++;
            }

            store.forEach(pq::offer);
            time += (pq.isEmpty() ? taskCount : n+1);
        }
        return time;
    }
}