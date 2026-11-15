class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> ans = new ArrayList<>();

        combinations(1, n, k, ans, new ArrayList<>());

        return ans;
    }

    void combinations(int curr, int n, int k, List<List<Integer>> ans, List<Integer> ds){
        if(ds.size()==k){
            ans.add(new ArrayList(ds));
            return;
        }
        for(int i=curr; i<=n; i++){
            ds.add(i);
            combinations(i+1, n, k, ans, ds);
            ds.remove(ds.size()-1);
        }
    }
}