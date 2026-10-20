class Solution {
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        int n = profits.length;

        // for the profits
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a,b) -> b-a
        );

        // 0 -> profits
        // 1 -> capital
        int[][] arr = new int[n][2];

        for(int i=0;i<n;i++){
            arr[i][0] = profits[i];
            arr[i][1] = capital[i];
        }
        
        // less captital first
        Arrays.sort(arr, (a,b)-> a[1]-b[1]);

        int track=0;

        for(int i=0;i<k;i++){
            while(track<n && arr[track][1]<= w){
                pq.add(arr[track][0]);
                track++;
            }

            if(pq.isEmpty()){
                break;
            }

            w+=pq.poll();
        }
        
        return w;
    }
}