package leetcode;

public class Besttimetobuysellstock {
	
	public static int maxProfit(int[] prices)
	{
		int minPrice=prices[0];
		int maxProfit=0;
		
		for(int price:prices)
		{
			int cost=price-minPrice;
			
			maxProfit=Math.max(maxProfit, cost);
			minPrice=Math.min(minPrice, price);
		}
		return maxProfit;
	}

	public static void main(String[] args) {
		
		int[] prices= {7,1,5,3,6,4};
		System.out.println("Maximum Profi is "+maxProfit(prices));
		

	}

}
