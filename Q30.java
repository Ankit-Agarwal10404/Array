<<<<<<< HEAD
//Q:30 WAJP to check if an array is strictly increasing.
// i/p: [2, 3, 7, 8, 9]
// o/p: Array is strictly increasing

class Q30 {
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6,6};
		display(arr);
		isStrictlyIncreased(arr);

	}

	public static void isStrictlyIncreased(int [] arr){
		boolean flag = false;
		for (int i = 1; i < arr.length; i++) {
			if(arr[i-1]>=arr[i]){
				flag=true;
			}
		}
		if(flag)
			System.out.println("is not Strictly increased");
		else
			System.out.println("is Strictly increased");
	}

	public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}

}
=======
//Q:30 WAJP to check if an array is strictly increasing.
// i/p: [2, 3, 7, 8, 9]
// o/p: Array is strictly increasing

class Q30 {
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6,6};
		display(arr);
		isStrictlyIncreased(arr);

	}

	public static void isStrictlyIncreased(int [] arr){
		boolean flag = false;
		for (int i = 1; i < arr.length; i++) {
			if(arr[i-1]>=arr[i]){
				flag=true;
			}
		}
		if(flag)
			System.out.println("is not Strictly increased");
		else
			System.out.println("is Strictly increased");
	}

	public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
