public class MaxProfit {
    public int maxProfit(int[] Arr) {

    int maxProfit = 0;
	int mini = Arr[0];
	
	for(int i=1;i<Arr.length;i++){
        int curProfit = Arr[i] - mini;
        maxProfit = Math.max(maxProfit,curProfit);
        mini = Math.min(mini,Arr[i]);
        }
	return maxProfit;
    }
    public static void main(String[] args) {
        MaxProfit maxProfit = new MaxProfit();
        int[] prices = {7,1,5,3,6,4};
        int result = maxProfit.maxProfit(prices);
        System.out.println("Maximum Profit: " + result);
    }
}
