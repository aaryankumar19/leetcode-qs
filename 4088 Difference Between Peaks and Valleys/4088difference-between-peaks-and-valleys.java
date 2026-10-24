class Solution {
    public int peakValleyDifference(int[] nums) {
        int n = nums.length;
        int peakSum = 0;
        int valeySum = 0;

        for(int i=1;i<n-1;i++){
            if(nums[i-1]<nums[i] && nums[i]>nums[i+1]){
                peakSum += nums[i];
            }

            if(nums[i-1]>nums[i] && nums[i+1]>nums[i]){
                valeySum += nums[i];
            }

        }
        return peakSum-valeySum;
    }
}