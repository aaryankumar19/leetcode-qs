class Solution {
    public boolean checkIfPangram(String sentence) {
        int[] arr = new int[26];

        for(int i=0;i<sentence.length();i++){
            arr[(int)sentence.charAt(i)-97]=1;
        }

        for(int n:arr){
            if(n==0){
                return false;
            }
        }

        return true;
    }
}