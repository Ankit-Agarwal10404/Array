<<<<<<< HEAD
//Q:18 WAJP to check array is a palindromic array or not. Return true or false accordingly.

class Q18{
    public static void main(String[] args){
        int[] arr={1,2,3,3,2,1};
        boolean result = isPalindromic(arr);
        display(arr);
        System.out.println("this array is palindrimic?\n"+ result);
    }
    public static boolean isPalindromic(int[]arr){
        int start=0,end=arr.length-1;
        while(start<end){
           if(arr[start] != arr[end]){
            return false;
           }
        start++;
        end--;
        }

        return true;
    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
=======
//Q:18 WAJP to check array is a palindromic array or not. Return true or false accordingly.

class Q18{
    public static void main(String[] args){
        int[] arr={1,2,3,3,2,1};
        boolean result = isPalindromic(arr);
        display(arr);
        System.out.println("this array is palindrimic?\n"+ result);
    }
    public static boolean isPalindromic(int[]arr){
        int start=0,end=arr.length-1;
        while(start<end){
           if(arr[start] != arr[end]){
            return false;
           }
        start++;
        end--;
        }

        return true;
    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
}