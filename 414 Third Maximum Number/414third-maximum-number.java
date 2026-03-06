class Solution {
    public int thirdMax(int[] nums) {
        int n = nums.length;

        Arrays.sort(nums);
        
        int result = nums[n-1];
        int count = 1;

        for(int i=n-1;i>=0;i--){
            if(nums[i]<result){
                result=nums[i];
                count++;
            }
            if(count==3){
                return nums[i];
            }
        }

        if(count<3){
            return nums[n-1];
        }

        return result;

    }
}