class Solution {
    public int[] sortedSquares(int[] nums) {
        // int n = nums.length;
        // for(int i=0;i<n;i++){
        //     nums[i] = nums[i]*nums[i];
        // }
        // Arrays.sort(nums);
        int n = nums.length;
        int[] newarr = new int[n];
        
        int left = 0;
        int right = n-1;
        int pos = n-1;
        
        while(left<=right){
            int leftsq = nums[left]*nums[left];
            int rightsq = nums[right]*nums[right];
            
            if (leftsq >= rightsq){
                newarr[pos] = leftsq;
                left++;
            }
            else{
                newarr[pos] = rightsq;
                right--;
            }
            pos--;
            
        }
        
        return newarr;
    }
}