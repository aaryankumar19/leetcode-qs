class Solution {
    public int[] getConcatenation(int[] nums) {
        // doing this qs just to maintain my streak
        int[] arr = new int[2*nums.length];

        for(int i=0;i<arr.length;i++){
            arr[i] = nums[i%nums.length];
        }

        return arr;
    }
}