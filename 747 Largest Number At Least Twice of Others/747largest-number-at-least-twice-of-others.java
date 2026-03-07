class Solution {
    public int dominantIndex(int[] nums) {
        int n = nums.length;
        int max_index = 0;
        for(int i=0;i<n;i++){
            if(nums[i]>nums[max_index]){
                max_index=i;
            }
        }
        for(int num:nums){
            // System.out.println(num);
            if(!(nums[max_index]>=2*num) && (nums[max_index]!=num)){
                return -1;
            }
        }
        return max_index;
    }
}