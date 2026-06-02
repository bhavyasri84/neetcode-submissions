class Solution {
    public int maxProfit(int[] nums) {

        //brute force O(n2)

    //     int maxProfit = 0;

    //     int buyAt ;
    //     int sellAt;
      
     
       


    //    for(int i=0 ; i < prices.length-1 ; i++){
    //         buyAt = prices[i];
    //         for(int j = i+1 ; j < prices.length ; j++){
    //             sellAt = prices[j];
    //             maxProfit = Math.max(maxProfit,sellAt-buyAt);
    //         }
        
    //    }

       
        

    //     return maxProfit;


    //idea is to buy at min price and sell at max price


    int buyAt = nums[0];
    int sellAt;
    int maxProfit = 0;

    for(int i=1 ; i < nums.length ; i++){
        sellAt = nums[i];
        maxProfit = Math.max(maxProfit,sellAt - buyAt);
        if(nums[i] < buyAt) buyAt = nums[i];
    }



        
    return maxProfit;
    }
}
