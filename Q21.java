<<<<<<< HEAD
// Q:21 WAJP to insert an element at certain position of the array.
// Original array:10 20 30 40 50 60 70
// Updated array:10 20 30 35 40 50 60 70

public class Q21 {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60};
        display(arr);
        arr=addElement(arr, 3,35);
        display(arr);

    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
    public static int[] addElement(int[] arr , int index, int val){
        if(index>arr.length || index<0){
            System.out.println("element cannot be added");
            return arr;
        }
        int[] b = new int[arr.length+1];
        b[index] = val;
        for (int i = 0; i < b.length; i++) {
            if(i<index)
                b[i]=arr[i];
            else if(i > index) 
                b[i]= arr[i-1];
        }
        return b;
    }
}
=======
// Q:21 WAJP to insert an element at certain position of the array.
// Original array:10 20 30 40 50 60 70
// Updated array:10 20 30 35 40 50 60 70

public class Q21 {
    public static void main(String[] args) {
        int[] arr = {10,20,30,40,50,60};
        display(arr);
        arr=addElement(arr, 3,35);
        display(arr);

    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}
    public static int[] addElement(int[] arr , int index, int val){
        if(index>arr.length || index<0){
            System.out.println("element cannot be added");
            return arr;
        }
        int[] b = new int[arr.length+1];
        b[index] = val;
        for (int i = 0; i < b.length; i++) {
            if(i<index)
                b[i]=arr[i];
            else if(i > index) 
                b[i]= arr[i-1];
        }
        return b;
    }
}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
