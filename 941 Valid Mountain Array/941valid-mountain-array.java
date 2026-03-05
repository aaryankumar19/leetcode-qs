class Solution {
    public boolean validMountainArray(int[] arr) {
        int n = arr.length;

        if(n<3)return false;

        int i = 0;
        boolean asc = false, desc = false;

        while((i<n-1) && arr[i]<arr[i+1]){
            asc=true;
            i++;
        }
        while((i<n-1) && arr[i]>arr[i+1]){
            desc=true;
            i++;
        }

        if(asc==true && desc==true && i==n-1){
            return true;
        }
        return false;
    }
}