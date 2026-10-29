class Solution {
    public int trap(int[] height) {
        int n = height.length;

        int[] maxLeft = new int[n];
        int[] maxRight = new int[n];

        for(int i=0;i<n;i++){
            if(i==0){
                maxLeft[i]=height[0];
                continue;
            }
            maxLeft[i] = Math.max(height[i], maxLeft[i-1]);
        }

        for(int i=n-1;i>=0;i--){
            if(i==n-1){
                maxRight[i]=height[n-1];
                continue;
            }
            maxRight[i] = Math.max(height[i], maxRight[i+1]);
        }

        int res = 0;

        for(int i=0;i<n;i++){
            res += Math.min(maxLeft[i], maxRight[i]) - height[i];
        }

        return res;
    }
}