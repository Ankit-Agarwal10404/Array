<<<<<<< HEAD
// Q:31WAJP to check whether a given array is in sorted order or not.
// i/p: [2, 7, 7, 8, 9]
// o/p: Array is sorted

class Q31 {
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6,6};
		display(arr);
		isStrictlyIncreased(arr);

	}

	public static void isStrictlyIncreased(int [] arr){
		boolean flag = false;
		for (int i = 1; i < arr.length; i++) {
			if(arr[i-1]>arr[i]){
				flag=true;
			}
		}
		if(flag)
			System.out.println("is not in sorted increased");
		else
			System.out.println("is in increased");
	}

	public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}

}
=======
// Q:31WAJP to check whether a given array is in sorted order or not.
// i/p: [2, 7, 7, 8, 9]
// o/p: Array is sorted

class Q31 {
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6,6};
		display(arr);
		isStrictlyIncreased(arr);

	}

	public static void isStrictlyIncreased(int [] arr){
		boolean flag = false;
		for (int i = 1; i < arr.length; i++) {
			if(arr[i-1]>arr[i]){
				flag=true;
			}
		}
		if(flag)
			System.out.println("is not in sorted increased");
		else
			System.out.println("is in increased");
	}

	public static void display(int[] arr) {
		for (int x : arr) {
			System.out.print(x + " ");
		}
		System.out.println();
	}

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
