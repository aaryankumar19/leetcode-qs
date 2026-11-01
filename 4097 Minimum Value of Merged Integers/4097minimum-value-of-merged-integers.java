class Solution {
    int merge(int a, int b){
        int mult = 1;
        int t=b;
        while(t>0){
            mult*=10;
            t=t/10;
        }
        
        return a*mult+b;
    }
    
    public int minMergedInteger(int[] nums) {
        int n = nums.length;
        int res = Integer.MAX_VALUE;

        for(int i=0;i<n; i+=2){
            int num = merge(nums[i],nums[i+1]);

            res = Math.min(res, num);
        }

        return res;
    }
}