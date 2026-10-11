class Solution {
    public boolean threeFibonacciSum(int n) {
        int a =0;
        int b=1;

        while(a+b+(a+b)<=n){
            if(a+b+a+b==n){
                return true;
            }
            int temp=a;
            a = b;
            b = temp+b;
        }

        return false;
    }
}