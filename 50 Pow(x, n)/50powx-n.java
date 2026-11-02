class Solution {
    public double myPow(double x, int n) {
        if(n == 0) {
            return 1;
        }

        long pow = (long)n;

        if(n < 0) {
            pow = -pow;
            return 1/calculate(x, pow);
        }

        return calculate(x, pow);
    }

    double calculate(double x, long n) {
        if(n == 0) {
            return 1;
        }

        double half = calculate(x, n / 2);

        if(n % 2 == 0) {
            return half * half;
        }

        return half * half * x;
    }
}