class Solution {
    boolean isPalindrome(String s){
        int n = s.length();
        if(n==1){
            return true;
        }

        int a = 0;
        int b = n-1;
        while(a<b){
            if(s.charAt(a)!=s.charAt(b)){
                return false;
            }
            a++;
            b--;
        }

        return true;
    }
    public String firstPalindrome(String[] words) {
        int n = words.length;

        for(int i=0;i<n;i++){
            if(isPalindrome(words[i])){
                return words[i];
            }
        }

        return "";
    }
}