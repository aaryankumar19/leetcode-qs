// class Solution {
//     public int[][] kClosest(int[][] points, int k) {
//         HashMap<Integer, Double> map = new HashMap<>();

//         PriorityQueue<Integer> pq= new PriorityQueue<>(
//             (a,b) -> Double.compare(map.get(b), map.get(a))
//         );

//         for(int i=0;i<points.length;i++){
//             Double distance = Math.sqrt(points[i][0]*points[i][0]+points[i][1]*points[i][1]); 
//             map.put(i, distance);

//             pq.offer(i);

//             if(pq.size()>k){
//                 pq.poll();
//             }
//         }

//         int[][] arr = new int[k][2];
//         for(int i=0;i<k;i++){
//             arr[i] = points[pq.poll()];
//         }

//         return arr;
//     }
// }



class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> {
                long da = (long) points[a][0] * points[a][0]
                        + (long) points[a][1] * points[a][1];

                long db = (long) points[b][0] * points[b][0]
                        + (long) points[b][1] * points[b][1];

                return Long.compare(db, da);
            }
        );

        for (int i = 0; i < points.length; i++) {
            pq.offer(i);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        int[][] result = new int[k][2];

        for (int i = 0; i < k; i++) {
            result[i] = points[pq.poll()];
        }

        return result;
    }
}
