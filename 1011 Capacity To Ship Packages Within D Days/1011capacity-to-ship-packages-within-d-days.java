class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int min=0;
        int max=0;
        for(int n: weights){
            min = Math.max(min,n);
            max=max+n;
        }
        
        while(min<max){
            int current_loaded=0;
            int days_taken=1;

            int mid = (min+max)/2;
            
            for(int w: weights){
                if(current_loaded+w>mid){
                    days_taken++;
                    current_loaded=0;
                }
                current_loaded+=w;
            }

            if(days_taken>days){
                min=mid+1;
            }
            else{
                max=mid;
            }
        }

        return min;

    }
}