class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> list = new ArrayList<List<Integer>>();

        int n = nums.length;
        Arrays.sort(nums);

        for(int i=0;i<n-1-1;i++){
            // bc duplicate skip karde, i forgot
            if(i>0 && nums[i]==nums[i-1]){
                continue;
            }
            int l=i+1;
            int r=n-1;

            while(l<r){
                int sum = nums[i]+nums[l]+nums[r];

                if (sum==0){
                    list.add(List.of(nums[i], nums[l], nums[r]));
                    l++;r--;
                    while(l<n && nums[l]==nums[l-1]){
                        l++;
                    }
                    while(r>0 && nums[r]==nums[r+1]){
                        r--;
                    }
                }
                else if(sum>0){
                    r--;
                }
                else{
                    l++;
                }
            }

        }

        return list;
    }
}