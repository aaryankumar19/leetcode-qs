class Solution {
    public boolean canVisitAllRooms(List<List<Integer>> rooms) {
        int n = rooms.size();
        boolean[] visited = new boolean[n];
        Queue<Integer> q = new LinkedList<>();

        q.offer(0);
        visited[0] = true;

        while(!q.isEmpty()){
            int key = q.poll();
            for(int i: rooms.get(key)){
                if(visited[i]){
                    continue;
                }
                else{
                    visited[i]=true;
                    q.offer(i);
                }
            }
        }

        for(boolean i : visited){
            if(!i){
                return false;
            }
        }

        return true;
    }
}