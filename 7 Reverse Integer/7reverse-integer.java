class Solution {
    public int reverse(int x) {
        int a =Math.abs(x);
        int b=0;
        int rev=0;
        boolean isNegative = (x<0) ? true:false;
        x = Math.abs(x);
        while(x>0){
            b = x%10;
            x = x/10;

            if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && b > 7)) return 0;
            if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE / 10 && b < -8)) return 0;
            
            rev = rev*10 + b;
        }
        if(isNegative){
            rev=rev*-1;
        }
        return rev;
    }
}