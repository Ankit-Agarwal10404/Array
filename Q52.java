<<<<<<< HEAD
// Q:52 WAJP to print all the elements of array exactly once.

public class Q52{
    public static void main(String[] args) {
        int[] arr = {21,4,5,21,23,4};
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        arrayFrequency(arr);
        
    }

    public static void arrayFrequency(int[] arr){
        int max = arr[0], min=arr[0];
        for (int i : arr) {
            if(i>max)
                max=i;
            else if(i<min)
                min=i;
        }
        int[] freq= new int[max-min+1];
        for (int i : arr) {
            freq[i-min]++;
        }
       
        for(int x=0; x < freq.length ; x++){
            if(freq[x]==1)
                System.out.println(x+min);
        }
    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}

}
=======
// Q:52 WAJP to print all the elements of array exactly once.

public class Q52{
    public static void main(String[] args) {
        int[] arr = {21,4,5,21,23,4};
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        arrayFrequency(arr);
        
    }

    public static void arrayFrequency(int[] arr){
        int max = arr[0], min=arr[0];
        for (int i : arr) {
            if(i>max)
                max=i;
            else if(i<min)
                min=i;
        }
        int[] freq= new int[max-min+1];
        for (int i : arr) {
            freq[i-min]++;
        }
       
        for(int x=0; x < freq.length ; x++){
            if(freq[x]==1)
                System.out.println(x+min);
        }
    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
