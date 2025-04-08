import java.util.HashMap;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();

        for(int i=0;i<nums.length-1;i++){
            if(nums[i]+nums[i+1]==target){
                return new int[]{i,i+1};
            }
            map.put(nums[i],i);
        }

        for(int i=0;i<nums.length;i++){
            Integer a = map.get(target-nums[i]);
            if (a != null && a != i){
                return new int[]{a,i};
            }
        }
        return new int[]{};
    }
}