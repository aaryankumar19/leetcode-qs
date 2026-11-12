class Solution {
    void perm(int ind, List<List<Integer>> list, int[] nums){
        if(ind>=nums.length){
            
            List<Integer> ds = new ArrayList<>();
            for(int i=0;i<nums.length;i++){
                ds.add(nums[i]);
            }
            list.add(new ArrayList<>(ds));
            return;
        }

        for(int i=ind; i<nums.length; i++){
            swap(nums, i, ind);
            perm(ind+1, list, nums);
            swap(nums, i, ind);
        }
    }

    void swap(int[] nums, int a, int b){
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }

    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();

        perm(0, list, nums);

        return list;
    }
}