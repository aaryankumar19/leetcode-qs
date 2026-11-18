class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);

        backtrack(ans, nums, 0, new ArrayList());

        return ans;
    }

    void backtrack(List<List<Integer>> ans, int[] nums, int ind, List<Integer> temp){
        ans.add(new ArrayList(temp));
        
        for(int i=ind;i<nums.length;i++){
            if(i!=ind && nums[i]==nums[i-1]){
                continue;
            }
            temp.add(nums[i]);
            backtrack(ans, nums, i+1, temp);
            temp.remove(temp.size()-1);
        }
    }
}