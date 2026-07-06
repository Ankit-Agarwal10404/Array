<<<<<<< HEAD
//WAJP to rotate all the elements of array k position to its left.

class Q26{
	public static void main(String[] args){
		int[] arr = {1,2,3,4,5,6,7};
		display(arr);
		reverseLeftKTimes(arr,2);
		display(arr);
	}
		public static void reverseLeftKTimes(int[] arr, int k){
			k =  k % arr.length;
			reverse(arr,0,arr.length-1);
			reverse(arr,0,arr.length-k-1);
			reverse(arr,arr.length-k,arr.length-1);
		}
	
		public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
		}

		public static void reverse(int[]arr , int start,int end){
		while(start<end){
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;
			}
		}
}
=======
//WAJP to rotate all the elements of array k position to its left.

class Q26{
	public static void main(String[] args){
		int[] arr = {1,2,3,4,5,6,7};
		display(arr);
		reverseLeftKTimes(arr,2);
		display(arr);
	}
		public static void reverseLeftKTimes(int[] arr, int k){
			k =  k % arr.length;
			reverse(arr,0,arr.length-1);
			reverse(arr,0,arr.length-k-1);
			reverse(arr,arr.length-k,arr.length-1);
		}
	
		public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
		}

		public static void reverse(int[]arr , int start,int end){
		while(start<end){
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;
			}
		}
}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
