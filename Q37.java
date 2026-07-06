<<<<<<< HEAD
// Q:37 WAJP to get sum of all the prime number elements from array.
class Q37 {
	public static void main(String[] args) {
		int[] arr1 = { 1,5,10,15,17,19,21,27 };
		display(arr1);
		printAndSumOfPRimeNumbers(arr1);

	}

	public static void printAndSumOfPRimeNumbers(int[] arr) {
		int sum=0;
		for (int i : arr) {
			if (isPrime(i)) {
				System.out.println(i + " is the prime number ");
				sum+=i;
			}
		}
		System.out.println("Total sum of prime number here is :"+sum);
	}

	public static boolean isPrime(int val) {
		if (val <= 1) {
			return false; // 0 and 1 are not prime
		}
		for (int i = 2; i < val; i++) {
			if (val % i == 0) {
				return false;
			}
		}
		return true;
	}

	public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}

}
=======
// Q:37 WAJP to get sum of all the prime number elements from array.
class Q37 {
	public static void main(String[] args) {
		int[] arr1 = { 1,5,10,15,17,19,21,27 };
		display(arr1);
		printAndSumOfPRimeNumbers(arr1);

	}

	public static void printAndSumOfPRimeNumbers(int[] arr) {
		int sum=0;
		for (int i : arr) {
			if (isPrime(i)) {
				System.out.println(i + " is the prime number ");
				sum+=i;
			}
		}
		System.out.println("Total sum of prime number here is :"+sum);
	}

	public static boolean isPrime(int val) {
		if (val <= 1) {
			return false; // 0 and 1 are not prime
		}
		for (int i = 2; i < val; i++) {
			if (val % i == 0) {
				return false;
			}
		}
		return true;
	}

	public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
