<<<<<<< HEAD
// Q:60 WAJP to return the element which has highest frequency in the array.
public class Q60{
    public static void main(String[] args) {
        int[] arr = {21,4,5,4,23,4};
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        System.out.println(getMaxFrequencyElement(arr));
        
    }

    public static int getMaxFrequencyElement(int[] arr){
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

        return element;
    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}

}
=======
// Q:60 WAJP to return the element which has highest frequency in the array.
public class Q60{
    public static void main(String[] args) {
        int[] arr = {21,4,5,4,23,4};
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        System.out.println(getMaxFrequencyElement(arr));
        
    }

    public static int getMaxFrequencyElement(int[] arr){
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

        return element;
    }

    public static void display(int[] arr){
		for(int x : arr){
			System.out.print(x+" ");
		}
		System.out.println();
	}

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
