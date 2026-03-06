class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> lst = new ArrayList<>();
        int n=nums.length;
        boolean[] isexists = new boolean[n+1];

        for(int num:nums){
            isexists[num]=true;
        }

        for(int i=1;i<=n;i++){
            if(isexists[i]==false){
                lst.add(i);
            }
        }

        return lst;
    }
}