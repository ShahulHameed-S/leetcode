class Solution {
    public double myPow(double x, int n) {
        long N = n;
        if (N < 0) {
            N = -N; 
        }        
        double res = 1;
        double current = x;
        while (N > 0) {
            if (N % 2 == 1) {
                res *= current;
            }
            current *= current;
            N /= 2;
        }
        if (n < 0) {
            return 1 / res;
        }
        return res;
    }
}

