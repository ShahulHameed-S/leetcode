class Solution {
    public int nthUglyNumber(int n) {
        int[] dp = new int[n];
        dp[0] = 1;
        int i2 = 0;
        int i3 = 0;
        int i5 = 0;

        for (int i = 1; i < n; i++) {
            int nu = Math.min(dp[i2] * 2, Math.min(dp[i3] * 3, dp[i5] * 5));
            dp[i] = nu;

            if (nu == dp[i2] * 2) {
                i2++;
            }
            if (nu == dp[i3] * 3) {
                i3++;
            }
            if (nu == dp[i5] * 5) {
                i5++;
            }
        }

        return dp[n - 1];
    }
}
