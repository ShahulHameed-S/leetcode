class Solution {
    public int maxProfit(int[] prices) {
        int min_price=prices[0];
        int max=0;
        int profit=0;
        for (int i=0;i<prices.length;i++){
            if (min_price>prices[i]){
                min_price=prices[i];
            }
            profit=prices[i]-min_price;
            max=Math.max(max,profit);
        }
        return max;
    }
}