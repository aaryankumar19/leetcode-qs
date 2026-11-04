class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int a=0;
        int b=k-1;
        int n = nums.length;
        double res = Integer.MIN_VALUE;
        double tempRes = 0;

        for(int i=0;i<k-1;i++){
            tempRes+=nums[i];
        }

        while(b<n){
            tempRes+=nums[b];
            res = Math.max(res, tempRes/k);
            tempRes-=nums[a];
            a++;
            b++;
        }

        return res;
    }
}