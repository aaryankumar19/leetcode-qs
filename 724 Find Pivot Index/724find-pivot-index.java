class Solution {
    public int pivotIndex(int[] nums) {
        int leftsum=0;
        int total = 0;
        int n = nums.length;
        
        for(int num: nums){
            total+=num;
        }
        
        for(int i=0;i<n;i++){
            if(leftsum==total-nums[i]){
                return i;
            }
            leftsum+=nums[i];
            total-=nums[i];
        }
                
        return -1;
        
    }
}