package DSA.Practice.SinglePass;

public class MaxProfit {
    public static void main(String[] args) {
        int[] prices = { 7, 1, 5, 3, 6, 4 };
        System.out.println("Max Profit is : " + findMaxProfit(prices));
        System.out.println("Max Profit (Alternative) is : " + findMaxProfitAlternative(prices));

    }

    static int findMaxProfit(int[] prices) {

        int minPrice = prices[0];
        int maxProfit = 0;

        for (int price : prices) {
            maxProfit = Math.max(maxProfit, price - minPrice);
            minPrice = Math.min(minPrice, price);
        }

        return maxProfit;
    }

    static int findMaxProfitAlternative(int[] prices) {

        int minPrice = prices[0];
        int maxProfit = 0;

        for (int price : prices) {

            if (price < minPrice)
                minPrice = price;
            else if (price - minPrice > maxProfit)
                maxProfit = price - minPrice;
        }

        return maxProfit;
    }
}
