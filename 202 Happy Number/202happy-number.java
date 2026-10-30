class Solution {
    public int square(int n){
        int num = 0;
        while(n>0){
            num += (n%10)*(n%10);
            n/=10;
        }

        return num;
    }

    public boolean isHappy(int n) {
        while(n!=1){
            n = square(n);
            System.out.println(n);
            if(n==4 || n==16){
                return false;
            }
        }

        return true;
    }
}