class Solution {
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> ans = new ArrayList<>();

        backtrack(ans, new ArrayList<>(), 1, k, n);

        return ans;

    }

    void backtrack(List<List<Integer>> ans, List<Integer> temp, int start, int k, int target){
        if(temp.size()==k && target==0){
            ans.add(new ArrayList(temp));
            return;
        }
        if(temp.size()>=k || target<=0){
            return;
        }

        for(int i=start; i<=9;i++){
            temp.add(i);

            backtrack(ans, temp, i+1, k, target-i);

            temp.remove(temp.size()-1);
        }
    }
}