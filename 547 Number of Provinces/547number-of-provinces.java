class Solution {
    public int findCircleNum(int[][] isConnected) {
        int n = isConnected.length;
        int res=0;

        boolean[] travelled = new boolean[n];

        for(int i=0;i<n;i++){
            if(!travelled[i]){
                res++;
                Queue<Integer> q = new LinkedList<>();
                q.add(i);
                travelled[i]=true;

                while(!q.isEmpty()){
                    int node = q.poll();
                    for(int j=0;j<n;j++){
                        if(isConnected[node][j]==1 && !travelled[j]){
                            travelled[j]=true;
                            q.offer(j);
                        }
                    }
                }
            }
        }

        return res;
    }
}