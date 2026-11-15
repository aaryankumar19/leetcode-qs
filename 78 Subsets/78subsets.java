class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();

        getSubsets(0, ans, nums, new ArrayList<>());

        return ans;
    }

    void getSubsets(int ind, List<List<Integer>> ans,int[] nums, List<Integer> ds){
        ans.add(new ArrayList(ds));
        if(ind==nums.length){
            return;
        }
        for(int i=ind; i<nums.length; i++){
            ds.add(nums[i]);
            getSubsets(i+1, ans, nums, ds);
            ds.remove(ds.size()-1);
        }
    }
}