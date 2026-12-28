class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int result = 0;
        int j = 0;
        for(int i=1; i<n; i++){
            if(prices[i] > prices[j]){
                if(prices[i] - prices[j] > result){
                    result = prices[i] - prices[j];
                }
            }else{
                j = i;
            }
        }
        return result;
    }
}