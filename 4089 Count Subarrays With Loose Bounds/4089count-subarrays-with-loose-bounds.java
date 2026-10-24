class Solution {
    public long countSubarrays(int[] nums, int minK, int maxK) {
        int n=nums.length;
        int a=0;
        int b=0;
        long count=0;

        for(int i=0; i<n; i++){
            if(nums[i]>=minK && nums[i]<=maxK){
                if(nums[a]>=minK && nums[a]<=maxK){
                    b=i;
                }
                else{
                    a=i;
                    b=i;
                }
            }
            else{
                if(nums[a]>=minK && nums[a]<=maxK){
                    long len = b-a+1;
                    count += (len*(len+1))/2;
                    a=i;b=i;
                }
            }
            
        }

        if(nums[a]>=minK && nums[a]<=maxK){
            long len = b-a+1;
            count+= (len*(len+1))/2;
        }

        return count;
    }
}