public class Buy_SellStocks{
    
    public static int buySellStocks(int prices[]){  // O(n)
        
        int buyPrice=Integer.MAX_VALUE;
        int maxProfit=0;

        for(int i=0;i<prices.length;i++){
            if(buyPrice<prices[i]){
                //profit
                int profit=prices[i]-buyPrice; // today's profit
                maxProfit=Math.max(maxProfit,profit);
            }
            else{
                buyPrice=prices[i];
            }

            
        }
        return maxProfit;

    }


    public static void main(String args[]){
        int prices[]={7,1,10,3,6,4};

        System.out.println(buySellStocks(prices));
    }
}
