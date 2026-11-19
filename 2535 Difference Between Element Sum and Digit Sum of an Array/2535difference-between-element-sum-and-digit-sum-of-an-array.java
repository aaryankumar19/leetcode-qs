class Solution {
    int digitSum(int num){
        int sum=0;
        while(num>0){
            sum+=num%10;
            num/=10;
        }

        return sum;
    }

    public int differenceOfSum(int[] nums) {
        int eleSum=0;
        int digSum=0;

        for(int i=0;i<nums.length;i++){
            eleSum += nums[i];
            digSum += digitSum(nums[i]);
        }

        return Math.abs(eleSum-digSum);
    }
}