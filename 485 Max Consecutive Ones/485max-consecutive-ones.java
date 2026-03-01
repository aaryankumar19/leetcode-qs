class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int perm = 0;
        int temp = 0;
        for (int x: nums){
            if(x==0){
                temp = 0;
                continue;
            }
            else{
                temp++;
            }
            if(temp>perm){
                perm = temp;
            }
            
        }
        return perm;
        
    }
}