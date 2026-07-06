<<<<<<< HEAD
// Q:27 WAJP find missing element from a given array which has a missing element in a range of n.
// N=7
// i/p: [7, 4,3, 0, 5, 1, 6]
// o/p: 2

class Q27 {
	public static void main(String[] args) {
		int[] arr = { 1,0,2,3,5 };
		display(arr);
		System.out.println("missing number is : "+missingNumber(arr));
		
	}

	public static int missingNumber(int[] nums) {
        int n = nums.length;
        int sum=n*(n+1)/2;
        int totalSum=0;
        for(int x : nums){
            totalSum=totalSum+x;
        }

        return sum-totalSum;
    }

	public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}

}
=======
// Q:27 WAJP find missing element from a given array which has a missing element in a range of n.
// N=7
// i/p: [7, 4,3, 0, 5, 1, 6]
// o/p: 2

class Q27 {
	public static void main(String[] args) {
		int[] arr = { 1,0,2,3,5 };
		display(arr);
		System.out.println("missing number is : "+missingNumber(arr));
		
	}

	public static int missingNumber(int[] nums) {
        int n = nums.length;
        int sum=n*(n+1)/2;
        int totalSum=0;
        for(int x : nums){
            totalSum=totalSum+x;
        }

        return sum-totalSum;
    }

	public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
