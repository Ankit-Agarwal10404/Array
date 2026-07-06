<<<<<<< HEAD
// Q:20 WAJP to remove an element from the certain position of the array.
// Original array:10 20 30 40 50 60 70
// Updated array:10 20 40 50 60 70

public class Q20 {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60};
        display(arr);
        arr=remove(arr, 3);
        display(arr);

    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
    public static int[] remove(int[] arr , int index){
        if(index>=arr.length || index<0){
            System.out.println("element cannot be removed");
            return arr;
        }
        int[] b = new int[arr.length-1];
        for (int i = 0; i < b.length; i++) {
            if(i<index)
                b[i]=arr[i];
            else 
                b[i]= arr[i+1];
        }
        return b;
    }
}
=======
// Q:20 WAJP to remove an element from the certain position of the array.
// Original array:10 20 30 40 50 60 70
// Updated array:10 20 40 50 60 70

public class Q20 {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60};
        display(arr);
        arr=remove(arr, 3);
        display(arr);

    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
    public static int[] remove(int[] arr , int index){
        if(index>=arr.length || index<0){
            System.out.println("element cannot be removed");
            return arr;
        }
        int[] b = new int[arr.length-1];
        for (int i = 0; i < b.length; i++) {
            if(i<index)
                b[i]=arr[i];
            else 
                b[i]= arr[i+1];
        }
        return b;
    }
}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
