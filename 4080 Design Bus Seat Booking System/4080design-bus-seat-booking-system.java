class BusBooking {
    public boolean[][] arr;
    public int[][] cost;
    int trackTime=0;
    int trackMinTime=0;

    public BusBooking(int n) {
        arr = new boolean[n][4];
        cost = new int[n][4];
    }
    
    public void toggle(String seat) {
        int row = Integer.parseInt(seat.substring(1))-1;  //-1 so one index back
        int col = seat.charAt(0)-'A';

        if(arr[row][col]){
            arr[row][col] = false;
            trackTime-=cost[row][col];
            trackMinTime--;
            cost[row][col] = 0;
        }
        else{
            int cost1 = 1;

            if(col==0 && arr[row][1]){
                cost1=3;
            }
            else if(col==3 && arr[row][2]){
                cost1=3;
            }

            arr[row][col]=true;

            trackTime+=cost1;
            trackMinTime++;
            cost[row][col]=cost1;
        }
    }
    
    public int getTotalTime() {
        return trackTime;
    }
    
    public int getMinTime() {
        return trackMinTime;
    }
}

/**
 * Your BusBooking object will be instantiated and called as such:
 * BusBooking obj = new BusBooking(n);
 * obj.toggle(seat);
 * int param_2 = obj.getTotalTime();
 * int param_3 = obj.getMinTime();
 */