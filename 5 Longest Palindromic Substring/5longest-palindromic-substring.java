class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        if(n==0){
            return "";
        }
        String result=s.substring(0,1);

        // odd
        for(int i=0;i<n;i++){
            int l=i-1;
            int r=i+1;

            while(l>=0 && r<n && s.charAt(l)==(s.charAt(r))){
                if(result.length() < r-l+1){
                    result=s.substring(l,r+1);
                }
                l--;r++;
            }
        }

        //even
        for(int i=0;i<n;i++){
            int l=i; int r=i+1;
        
            while(l>=0 && r<n && s.charAt(l)==s.charAt(r)){
                if(result.length() <= r-l+1){
                    result=s.substring(l,r+1);
                }
                l--;r++;
            }
        }

        return result;
    }
}