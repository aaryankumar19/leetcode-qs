class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;
        int carry=1;
        int i = n-1;
        while(i>=0 && carry==1){
            digits[i]++;
            if(digits[i]==10){
                digits[i]=0;
                carry=1;
            }else{
                carry=0;
            }
            if(i==0 && carry==1){
                int[] newarr = new int[n+1];
                newarr[0]=1;
                return newarr;
            }
            i--;
            
        }
        return digits;
    }
}