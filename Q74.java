<<<<<<< HEAD

// Q74 leetcode 2595
public class Q74{
    static int a;
    public static void main(String[] args) {
        int num = 50;

        int[] arr = evenOddBit(num);
        display(arr);
       
    }

     public static int[] evenOddBit(int n) {
        String bitString = binaryConvert(n);
        int[] resultArray = countOneBit(bitString);
        return resultArray; 
    }
    public static String binaryConvert(int n){
         String res="";
        while(n != 0){
            res = res+(n%2);
            n=n/2;
        }

        return res;
    }

    public static int[] countOneBit(String res){
        int evenCount=0, oddCount=0;
        
        for(int i=0; i<res.length();i++){
            if(res.charAt(i)=='1'){
                if(i%2==0){
                    oddCount++;
                }else{
                    evenCount++;
                }
            }
        }
        return new int[]{oddCount,evenCount};
    }



    public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

}
=======

// Q74 leetcode 2595
public class Q74{
    static int a;
    public static void main(String[] args) {
        int num = 50;

        int[] arr = evenOddBit(num);
        display(arr);
       
    }

     public static int[] evenOddBit(int n) {
        String bitString = binaryConvert(n);
        int[] resultArray = countOneBit(bitString);
        return resultArray; 
    }
    public static String binaryConvert(int n){
         String res="";
        while(n != 0){
            res = res+(n%2);
            n=n/2;
        }

        return res;
    }

    public static int[] countOneBit(String res){
        int evenCount=0, oddCount=0;
        
        for(int i=0; i<res.length();i++){
            if(res.charAt(i)=='1'){
                if(i%2==0){
                    oddCount++;
                }else{
                    evenCount++;
                }
            }
        }
        return new int[]{oddCount,evenCount};
    }



    public static void display(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
