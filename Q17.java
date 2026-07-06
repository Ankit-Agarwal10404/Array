<<<<<<< HEAD
//Q:17 WAJP to reverse 1st half and 2nd half elements of array.

class Q17{
    public static void main(String[] arg){
        int[] arr={10,20,30,40,50,60,70};
        int len = arr.length-1;
        display(arr);
        reverse(arr,0,len/2);
        reverse(arr,len/2+1,len);
        display(arr);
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

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
=======
//Q:17 WAJP to reverse 1st half and 2nd half elements of array.

class Q17{
    public static void main(String[] arg){
        int[] arr={10,20,30,40,50,60,70};
        int len = arr.length-1;
        display(arr);
        reverse(arr,0,len/2);
        reverse(arr,len/2+1,len);
        display(arr);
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

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
}