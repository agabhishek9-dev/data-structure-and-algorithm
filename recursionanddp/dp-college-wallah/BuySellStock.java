public class BuySellStock {
    static int maxProfit(int[] prices, int profit){
        if(prices.length<1) return profit;

        int buyPrice = prices[0];
        int[] nextArr = new int[prices.length-1];

        for(int i=1;i<prices.length;i++){
            nextArr[i-1]=prices[i];
            if(prices[i]-buyPrice>0){
                profit = prices[i]-buyPrice;
            }
            maxProfit(nextArr, profit);
        }
        return profit;

    }

    public static void main(String[] args) {
        int profit = 0;
        int[] prices = {7,1,5,3,6,4};
        int res = maxProfit(prices, profit);
        System.out.println(res);
    }
}
