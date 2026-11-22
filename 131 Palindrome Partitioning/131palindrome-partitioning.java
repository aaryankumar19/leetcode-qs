class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();

        backtrack(ans, 0, s.length(), s, new ArrayList<>());

        return ans;
    }

    void backtrack(List<List<String>> ans, int ind, int n, String s, List<String> temp){
        if(ind>=n){
            ans.add(new ArrayList(temp));
            return;
        }

        for(int i=ind; i<n; i++){
            String sub = s.substring(ind, i+1);
            if(isPalindrome(sub)){
                temp.add(sub);
                backtrack(ans, i+1, n, s, temp);
                temp.remove(temp.size()-1);
            }
        }
    }

    boolean isPalindrome(String s){
        int l=0;
        int r=s.length()-1;

        while(l<=r){
            if(s.charAt(l)!=s.charAt(r)){
                return false;
            }
            l++;
            r--;
        }

        return true;
    }
}