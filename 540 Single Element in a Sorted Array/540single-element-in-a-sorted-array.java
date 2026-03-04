class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n=nums.length;
        int i=0, j=n-1, k=n/2;

        while(i<j){
            k = (i+j)/2;

            if(k%2==1){
                k--;
            }
            
            if(nums[k]==nums[k+1]){
                i = k+2;
            }
            else{
                j = k;
            }
        }

        return nums[i];

    }
}