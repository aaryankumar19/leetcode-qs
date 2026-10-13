class Solution {
    public String frequencySort(String s) {
        // maybe using hahmap would be a good idea

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            map.put(c, map.getOrDefault(c, 0)+1);
        }

        PriorityQueue<Character> pq = new PriorityQueue<>(
            (a,b) -> Integer.compare(map.get(b), map.get(a))
        );

        for(char c: map.keySet()){
            pq.offer(c);
        }

        StringBuilder sb = new StringBuilder();

        while(!pq.isEmpty()){
            char c = pq.poll();
            int size = map.get(c);
            while(size>0){
                sb.append(c);
                size--;
            }
        }

        return sb.toString();
    }
}