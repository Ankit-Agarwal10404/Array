<<<<<<< HEAD
// Q:39 WAJP to store first n prime numbers into array
class Q39{
	public static void main(String[] args) {

		int[] arr=firstNPimeNumber(5);
		display(arr);

	}

	public static int[] firstNPimeNumber(int n) {
		
		int[] resultArray = new int[n];
		int indx=0;

		for (int i = 2; ; i++) {
			if (indx==n) {
				break;
			}
			if (isPrime(i)) {
				resultArray[indx++] =i;
			}
		}
		return resultArray;
	}

	public static boolean isPrime(int n){
		for (int i = 2; i < n; i++) {
			if(n%i==0)
				return false;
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
// Q:39 WAJP to store first n prime numbers into array
class Q39{
	public static void main(String[] args) {

		int[] arr=firstNPimeNumber(5);
		display(arr);

	}

	public static int[] firstNPimeNumber(int n) {
		
		int[] resultArray = new int[n];
		int indx=0;

		for (int i = 2; ; i++) {
			if (indx==n) {
				break;
			}
			if (isPrime(i)) {
				resultArray[indx++] =i;
			}
		}
		return resultArray;
	}

	public static boolean isPrime(int n){
		for (int i = 2; i < n; i++) {
			if(n%i==0)
				return false;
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
