class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> list = new ArrayList<>();

        for(int i=0;i<n;i++){
            list.add(new ArrayList());
        }

        for(int[] edge : edges){
            int a = edge[0];
            int b = edge[1];

            list.get(a).add(b);
            list.get(b).add(a);
        }

        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[n];

        q.offer(source);
        visited[source] = true;

        while(!q.isEmpty()){
            int node = q.poll();

            if(node==destination){
                return true;
            }

            for(int k : list.get(node)){
                if(!visited[k]){
                    visited[k] = true;
                    q.add(k);
                }
            }
        }

        return false;
    }
}