<<<<<<< HEAD
// Q:38 WAJP to print and count all the palindrome number elements from array
class Q38 {
	public static void main(String[] args) {
		int[] arr1 = { 1221, 76, 606, 86 };
		display(arr1);
		printAndCountPalindrome(arr1);

	}

	public static void printAndCountPalindrome(int[] arr) {
		int count = 0;
		for (int i : arr){
			if (isPalindrome(i)) {
				System.out.println(i + " is the palindrome number ");
				count++;
			}
	}

		System.out.println("Total Number of Palindrom number here is :"+count);
	}

	public static boolean isPalindrome(int value) {
		int val = value;
		int rev = 0;
		while (val != 0) {
			rev = rev * 10 + (val % 10);
			val = val / 10;
		}
		// System.out.println("rev is :"+ rev );
		if (value == rev) {
			return true;
		} else {
			return false;
		}
	}

	public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}

}
=======
// Q:38 WAJP to print and count all the palindrome number elements from array
class Q38 {
	public static void main(String[] args) {
		int[] arr1 = { 1221, 76, 606, 86 };
		display(arr1);
		printAndCountPalindrome(arr1);

	}

	public static void printAndCountPalindrome(int[] arr) {
		int count = 0;
		for (int i : arr){
			if (isPalindrome(i)) {
				System.out.println(i + " is the palindrome number ");
				count++;
			}
	}

		System.out.println("Total Number of Palindrom number here is :"+count);
	}

	public static boolean isPalindrome(int value) {
		int val = value;
		int rev = 0;
		while (val != 0) {
			rev = rev * 10 + (val % 10);
			val = val / 10;
		}
		// System.out.println("rev is :"+ rev );
		if (value == rev) {
			return true;
		} else {
			return false;
		}
	}

	public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
