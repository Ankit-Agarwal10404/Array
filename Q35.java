<<<<<<< HEAD
// Q:35 WAJP to print true if all the elements in two arrays are same otherwise print false.
class Q35{
	public static void main(String[] args) {
		int[] arr1 = {1,2,3,4,5,6};
		int[] arr2 = {1,22,3,4,5,6};
		display(arr1);
		display(arr2);
		System.out.println("there array are same :"+compareTwoArray(arr1,arr2));
		

	}

	public static boolean compareTwoArray(int[] arr1, int[] arr2) {
		if(arr1.length != arr2.length)
			return false;
        for (int i = 0; i < arr2.length; i++) {
			if(arr1[i]!=arr2[i]){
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
// Q:35 WAJP to print true if all the elements in two arrays are same otherwise print false.
class Q35{
	public static void main(String[] args) {
		int[] arr1 = {1,2,3,4,5,6};
		int[] arr2 = {1,22,3,4,5,6};
		display(arr1);
		display(arr2);
		System.out.println("there array are same :"+compareTwoArray(arr1,arr2));
		

	}

	public static boolean compareTwoArray(int[] arr1, int[] arr2) {
		if(arr1.length != arr2.length)
			return false;
        for (int i = 0; i < arr2.length; i++) {
			if(arr1[i]!=arr2[i]){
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
