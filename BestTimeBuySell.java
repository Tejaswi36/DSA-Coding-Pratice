class BestTimeBuySell {
	public static void main(String[] args){
		int[] nums = {7,1,5,3,6,4};
		System.out.println(bestTime(nums));
	}

	public static int bestTime(int[] prices){
		int buy = prices[0];
		int profit = 0;
		for(int j = 1; j < prices.length ; j++){
			if(buy > prices[j]){
				buy = prices[j];
			}else if(prices[j] - buy > profit){
				profit = prices[j] - buy;
			}
		}
		return profit;
	}
}