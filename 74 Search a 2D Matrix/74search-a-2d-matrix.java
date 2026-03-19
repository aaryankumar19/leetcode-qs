class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        // int top=0;
        // int bottom= matrix.length-1;

        // while(top<=bottom){
        //     int mid=(top+bottom)/2;
        //     if(matrix[mid][0]==target){
        //         return true;
        //     }
        //     if(matrix[mid][0]>target){
        //         bottom=mid-1;
        //     }
        //     else{
        //         top=mid+1;
        //     }
        // }
        // if(top==0)return false;
        // top--;

        // int left=0;
        // int right=matrix[0].length-1;

        // while(left<=right){
        //     int mid=(left+right)/2;
        //     System.out.println(mid);
        //     if(matrix[top][mid]==target){
        //         return true;
        //     }
        //     else if(matrix[top][mid]<target){
        //         left=mid+1;
        //     }
        //     else{
        //         right=mid-1;
        //     }
        // }

        // return false;

        int rows = matrix.length;
        int cols = matrix[0].length;

        int row=0;
        int col=cols-1;

        while(row<rows && col>-1){
            if(matrix[row][col]==target){
                return true;
            }
            if(matrix[row][col]>target){
                col--;
            }
            else{
                row++;
            }
        }

        return false;

    }
}