class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        if(n==1){
            return 0;
        }

        int first=0;
        while(nums[first]!=0){
            first++;
        }

        boolean asc = true;
        boolean desc = true;

        for(int i=1; i<n; i++){
            int val = nums[(first+i)%n];

            if(val!=i){
                asc = false;
            }
            if(val!= n-i){
                desc = false;
            }

            if(!asc && !desc){
                return -1;
            }
        }

        if(asc){
            return Math.min(first, n-first+2);
        }

        return Math.min(n-first, first+2);
    }
}