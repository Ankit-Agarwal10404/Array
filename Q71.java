<<<<<<< HEAD

// Q71 You are given an integer array nums. The unique elements of an array are the elements that appear exactly once in the array.
public class Q71{
    public static void main(String[] args) {
        int[] arr = {1,2,1,3,2,5};
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        int result = sumOfUnique(arr);
        //display(result);
        System.out.println(result);

    }

     public static int sumOfUnique(int[] arr) {
         int max = arr[0], min = arr[0];
        for (int i : arr) {
            if (i > max)
                max = i;
            else if (i < min)
                min = i;
        }

        int[] freq = new int[max - min + 1];
        for (int i : arr) {
            freq[i - min]++;
        }

        int sum=0;

        for(int i=0;i<freq.length;i++){
            if(freq[i]==1){
                sum= sum+(i+min);
            }
        }

        return sum;

    }

    public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

}
=======

// Q71 You are given an integer array nums. The unique elements of an array are the elements that appear exactly once in the array.
public class Q71{
    public static void main(String[] args) {
        int[] arr = {1,2,1,3,2,5};
        display(arr);
        System.out.println("==========Displaying feq of Array elements======");
        int result = sumOfUnique(arr);
        //display(result);
        System.out.println(result);

    }

     public static int sumOfUnique(int[] arr) {
         int max = arr[0], min = arr[0];
        for (int i : arr) {
            if (i > max)
                max = i;
            else if (i < min)
                min = i;
        }

        int[] freq = new int[max - min + 1];
        for (int i : arr) {
            freq[i - min]++;
        }

        int sum=0;

        for(int i=0;i<freq.length;i++){
            if(freq[i]==1){
                sum= sum+(i+min);
            }
        }

        return sum;

    }

    public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
