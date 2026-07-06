<<<<<<< HEAD
// Q:25 WAJP to rotate each element of an array by one position in left side.
// Original array:10 20 30 40 50 60 70
// Rotated array:20 30 40 50 60 70 10


class Q25{
    public static void main(String[] args){
		int[] arr = {1,2,3,4,5,6,7};
		display(arr);
		reverseLeftOneTimes(arr);
		display(arr);
	}

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}

    public static void reverseLeftOneTimes(int[] arr){
        int temp=arr[0];
        for(int i = 1 ;i< arr.length;i++){
            arr[i-1]=arr[i];
        }
        arr[arr.length-1]=temp;
    }
=======
// Q:25 WAJP to rotate each element of an array by one position in left side.
// Original array:10 20 30 40 50 60 70
// Rotated array:20 30 40 50 60 70 10


class Q25{
    public static void main(String[] args){
		int[] arr = {1,2,3,4,5,6,7};
		display(arr);
		reverseLeftOneTimes(arr);
		display(arr);
	}

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}

    public static void reverseLeftOneTimes(int[] arr){
        int temp=arr[0];
        for(int i = 1 ;i< arr.length;i++){
            arr[i-1]=arr[i];
        }
        arr[arr.length-1]=temp;
    }
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
}