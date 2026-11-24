class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        boolean[][] isVisited = new boolean[m][n];

        int res = 0;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]=='1' && !isVisited[i][j]){
                    res++;
                    dfs(i, j, grid, isVisited);
                }
            }
        }

        return res;
    }

    void dfs(int i, int j, char[][] grid, boolean[][] isVisited){
        Queue<List<Integer>> q = new LinkedList<>();
        q.offer(new ArrayList(List.of(i,j)));
        isVisited[i][j] = true;


        while(!q.isEmpty()){
            int a = q.peek().get(0);
            int b = q.peek().get(1);
            q.poll();

            //downwards
            if(a<grid.length-1 && grid[a+1][b]=='1' && !isVisited[a+1][b]){
                q.offer(new ArrayList(List.of(a+1,b)));
                isVisited[a+1][b] = true;
            }

            // rightwards
            if(b<grid[0].length-1 && grid[a][b+1]=='1' && !isVisited[a][b+1]){
                q.offer(new ArrayList(List.of(a,b+1)));
                isVisited[a][b+1] = true;
            }

            // upwards
            if(a>0 && grid[a-1][b]=='1' && !isVisited[a-1][b]){
                q.offer(new ArrayList<>(List.of(a-1, b)));
                isVisited[a-1][b] = true;
            }

            // leftwards
            if(b>0 && grid[a][b-1]=='1' && !isVisited[a][b-1]){
                q.offer(new ArrayList<>(List.of(a, b-1)));
                isVisited[a][b-1] = true;
            }
        }
    }
}