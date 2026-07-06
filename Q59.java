<<<<<<< HEAD
// Q:59 WAJP to print the element and its frequency which has appeared for the maximum time in the array
public class Q59{
    public static void main(String[] args) {
        int[] arr = {21,4,5,4,23,4};
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        getAndPrintMaxFrequencyElement(arr);
        
    }

    public static void getAndPrintMaxFrequencyElement(int[] arr){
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


       int maxFreq = 1;
       int element=arr[0];
        for(int x=0; x < freq.length ; x++){
            if(maxFreq<freq[x]){
                maxFreq=freq[x];
                element=x+min;
            }
        }

        System.out.println("Maximum frequency of element "+ element +" is "+maxFreq);
    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}

}
=======
// Q:59 WAJP to print the element and its frequency which has appeared for the maximum time in the array
public class Q59{
    public static void main(String[] args) {
        int[] arr = {21,4,5,4,23,4};
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        getAndPrintMaxFrequencyElement(arr);
        
    }

    public static void getAndPrintMaxFrequencyElement(int[] arr){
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


       int maxFreq = 1;
       int element=arr[0];
        for(int x=0; x < freq.length ; x++){
            if(maxFreq<freq[x]){
                maxFreq=freq[x];
                element=x+min;
            }
        }

        System.out.println("Maximum frequency of element "+ element +" is "+maxFreq);
    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
