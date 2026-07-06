<<<<<<< HEAD
//Q:4For the given array of Strings, print the largest string.
public class Q4 {
    public static void main(String[] args) {
        String[] arr1 = new String[]{"asda","efsdsdfsdf","sdfsdf",};
        disp(arr1);

        System.out.println("largest string is : "+printLargeString(arr1));
    }

    public static String printLargeString(String[] str){
        String res=str[0];
       
        for (String string : str) {
            if(string.length()>res.length()){
                res=string;
            }
        }
        return res;
    }
   
    public static void disp(String[] arr){
        for (String i : arr) {
            System.out.print(i.length()+" ");
        }
        System.out.println();
    }
}
=======
//Q:4For the given array of Strings, print the largest string.
public class Q4 {
    public static void main(String[] args) {
        String[] arr1 = new String[]{"asda","efsdsdfsdf","sdfsdf",};
        disp(arr1);

        System.out.println("largest string is : "+printLargeString(arr1));
    }

    public static String printLargeString(String[] str){
        String res=str[0];
       
        for (String string : str) {
            if(string.length()>res.length()){
                res=string;
            }
        }
        return res;
    }
   
    public static void disp(String[] arr){
        for (String i : arr) {
            System.out.print(i.length()+" ");
        }
        System.out.println();
    }
}
>>>>>>> ac07e7b0374c917fad4be779d4200fac9ca63f73
