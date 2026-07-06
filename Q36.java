<<<<<<< HEAD
// Q:36 WAJP to print and count all the prime number elements from array.
class Q36 {
	public static void main(String[] args) {
		int[] arr1 = { 1,5,10,15,17,19,21,27 };
		display(arr1);
		printAndCountPrimeNUmbers(arr1);

	}

	public static void printAndCountPrimeNUmbers(int[] arr) {
		int count=0;
		for (int i : arr) {
			if (isPrime(i)) {
				System.out.println(i + " is the prime number ");
				count++;
			}
		}
		System.out.println("Total number of prime number here is :"+count);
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
// Q:36 WAJP to print and count all the prime number elements from array.
class Q36 {
	public static void main(String[] args) {
		int[] arr1 = { 1,5,10,15,17,19,21,27 };
		display(arr1);
		printAndCountPrimeNUmbers(arr1);

	}

	public static void printAndCountPrimeNUmbers(int[] arr) {
		int count=0;
		for (int i : arr) {
			if (isPrime(i)) {
				System.out.println(i + " is the prime number ");
				count++;
			}
		}
		System.out.println("Total number of prime number here is :"+count);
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
