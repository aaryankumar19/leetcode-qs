class Solution {
    public static int sum(int n){
        int sum=0;
        while(n!=0){
            sum+=n%10;
            n=n/10;
        }

        return sum;
    }

    public int addDigits(int num) {
        int res=num;
        while(res>9){
            res=sum(res);
        }

        return res;
    }
}