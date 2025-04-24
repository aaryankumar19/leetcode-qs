class Solution {
    public int maxArea(int[] height) {
        int n = height.length;
        int left = 0; int right = n-1;
        int max = 0;
        while(left<right){
            if(Math.min(height[left],height[right])*Math.abs(left-right)>max){
                max = Math.min(height[left],height[right])*Math.abs(left-right);
            }
            if(height[left]>height[right]){
                right--;
            }else{
                left++;
            }
        }
        return max;
    }
}