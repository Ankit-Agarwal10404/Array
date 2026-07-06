<<<<<<< HEAD
//Q:23
// WAJP to rotate all the elements of array k 
// position to its right.
// array[] = {1,2,3,4,5,6,7} , 
// k=2 
// Output: {6, 7, 1, 2, 3, 4, 5}


class Q23{
	public static void main(String[] args){
		int[] arr1 = {1,2,3,4,5,6,7};
		display(arr1);
		rotateArrayByKRight(arr1,2);
		display(arr1);

	}

	public static void display(int[] n){
		for(int x : n){
			System.out.print(x+ " ");
		}
		System.out.println();
	}

	public static void rotateArrayByKRight(int[] n , int k){
		reverseArray(n , 0 , n.length-1);
		reverseArray(n , 0 , k-1);
		reverseArray(n , k,n.length-1);
		
	}

	public static void reverseArray(int[] arr , int start , int end){
		while(start<end){
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;	
		}
	}

=======
//Q:23
// WAJP to rotate all the elements of array k 
// position to its right.
// array[] = {1,2,3,4,5,6,7} , 
// k=2 
// Output: {6, 7, 1, 2, 3, 4, 5


class Q23{
	public static void main(String[] args){
		int[] arr1 = {1,2,3,4,5,6,7};
		display(arr1);
		rotateArrayByKRight(arr1,2);
		display(arr1);

	}

	public static void display(int[] n){
		for(int x : n){
			System.out.print(x+ " ");
		}
		System.out.println();
	}

	public static void rotateArrayByKRight(int[] n , int k){
		reverseArray(n , 0 , n.length-1);
		reverseArray(n , 0 , k-1);
		reverseArray(n , k,n.length-1);
		
	}

	public static void reverseArray(int[] arr , int start , int end){
		while(start<end){
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;	
		}
	}

>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
}