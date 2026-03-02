class Solution {
//     public static int[] insert(int[] arr, int val, int index){
//         int len = arr.length;
//         for(int i=len-1;i>=index;i--){
//             arr[i] = arr[i-1];
//         }
//         arr[index] = val;
//         return arr;
//     }
    
    public void duplicateZeros(int[] arr) {
//         int n = arr.length;
        
//         for(int i=0;i<n-1;i++){
//             if(arr[i]==0){
//                 Solution.insert(arr, 0, ++i);
//             }
//         }
        
        int zeros = 0;
        for(int num: arr){
            if (num==0){
                zeros++;
            }
        }
        
        int n = arr.length;
        int i = n-1;
        int j = n + zeros - 1;
        
        while(i>=0){
            if(j<n){
                arr[j] = arr[i];
            }
            if(arr[i]==0){
                j--;
                if(j<n){
                    arr[j] = 0;
                }
            }
            j--;
            i--;
        }
        // return arr;
    }
}