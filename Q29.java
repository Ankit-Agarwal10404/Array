<<<<<<< HEAD
//Q:29 Best Time to Buy and Sell Stock

class Q29 {
	public static void main(String[] args) {
		int[] arr = {7,6,4,3,1};
		display(arr);
		System.out.println( maxProfit(arr));

	}

	public static int maxProfit(int[] prices) {
		int minPrice = Integer.MAX_VALUE;
		int maxProfit = 0;

		for (int nums : prices) {
			if (nums < minPrice) {
				minPrice = nums;
			}
			int profit = nums - minPrice;
			if (profit > maxProfit) {
				maxProfit = profit;
			}

		}

		return maxProfit;
	}

	public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}

}
=======
//Q:29 Best Time to Buy and Sell Stock

class Q29 {
	public static void main(String[] args) {
		int[] arr = {7,6,4,3,1};
		display(arr);
		System.out.println( maxProfit(arr));

	}

	public static int maxProfit(int[] prices) {
		int minPrice = Integer.MAX_VALUE;
		int maxProfit = 0;

		for (int nums : prices) {
			if (nums < minPrice) {
				minPrice = nums;
			}
			int profit = nums - minPrice;
			if (profit > maxProfit) {
				maxProfit = profit;
			}

		}

		return maxProfit;
	}

	public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
