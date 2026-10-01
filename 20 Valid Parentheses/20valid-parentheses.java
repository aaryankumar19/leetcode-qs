class Solution {
    public boolean isValid(String s) {
        int len = s.length();
        char[] arr = new char[len];

        int j = 0;

        for(int i=0;i<len;i++){
            if(s.charAt(i)=='(' || s.charAt(i)=='{' || s.charAt(i)=='['){
                arr[j]=s.charAt(i);
                j++;
            }
            else{
                if(j==0){
                    return false;
                }
                else if(s.charAt(i)==')' && arr[j-1]=='('){
                    j--;
                }
                else if(s.charAt(i)=='}' && arr[j-1]=='{'){
                    j--;
                }
                else if(s.charAt(i)==']' && arr[j-1]=='['){
                    j--;
                }
                else{
                    return false;
                }
            }
            
        }

        return j==0;
    }
}