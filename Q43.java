<<<<<<< HEAD
// Q:43 WAJP to print all  the prime numbers up to n by using Sieve of Eratosthenes mechanism
class Q43 {
	public static void main(String[] args) {
		int n = 10;

		System.out.println(countPrimes(n));

	}

	public static int countPrimes(int n) {
		if (n < 2)
			return 0;
		boolean[] arr = new boolean[n];
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			arr[i] = true;
		}
		arr[0] = false;
		arr[1] = false;
		for (int i = 2; i * i < n; i++) {
			if (isPrime(i)) {
				for (int j = i * i; j < n; j += i) {
					arr[j] = false;
				}
			}
		}

		for (int i = 0; i < arr.length; i++) {
			if (arr[i])
				count++;
		}
		return count;
	}

	public static boolean isPrime(int num) {
		for (int i = 2; i * i < num; i++) {
			if (num % i == 0) {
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
// Q:43 WAJP to print all  the prime numbers up to n by using Sieve of Eratosthenes mechanism
class Q43 {
	public static void main(String[] args) {
		int n = 10;

		System.out.println(countPrimes(n));

	}

	public static int countPrimes(int n) {
		if (n < 2)
			return 0;
		boolean[] arr = new boolean[n];
		int count = 0;
		for (int i = 0; i < arr.length; i++) {
			arr[i] = true;
		}
		arr[0] = false;
		arr[1] = false;
		for (int i = 2; i * i < n; i++) {
			if (isPrime(i)) {
				for (int j = i * i; j < n; j += i) {
					arr[j] = false;
				}
			}
		}

		for (int i = 0; i < arr.length; i++) {
			if (arr[i])
				count++;
		}
		return count;
	}

	public static boolean isPrime(int num) {
		for (int i = 2; i * i < num; i++) {
			if (num % i == 0) {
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
