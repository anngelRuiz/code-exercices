package logic.algomap;

public class MaxProfix {

    public static void main(String[] args) {

        // Example 1
        int[] prices1 = {7, 1, 5, 3, 6, 4};
        System.out.println("Max Profit for prices1: " + maxProfit(prices1)); // Output: 5

        // Example 2
        int[] prices2 = {7, 6, 4, 3, 1};
        System.out.println("Max Profit for prices2: " + maxProfit(prices2)); // Output: 0
    }

    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for(int price: prices){

            if(price < minPrice){
                minPrice = price;
            }


            int profit = price -minPrice;
            if(profit > maxProfit){
                maxProfit = profit;
            }
        }

        return maxProfit;
    }
}
