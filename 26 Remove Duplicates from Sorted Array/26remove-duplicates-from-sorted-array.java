class Solution {
    public int removeDuplicates(int[] nums) {
        int i=0;
        int j=0;
        int n=nums.length;
        
        if(n>=2){
            j=1;
        }
        
        while(j<=n-1){
            if(nums[i]==nums[j]){
                j++;
            }else{
                i++;
                nums[i] = nums[j];
            }
        }
        return i+1;
    }
}